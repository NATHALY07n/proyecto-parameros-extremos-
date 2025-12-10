package com.parametros.extremos.tourismadmin.service;

import com.parametros.extremos.tourismadmin.model.Media;
import com.parametros.extremos.tourismadmin.repository.MediaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class MediaService {

    private final MediaRepository mediaRepository;

    // Max file size in bytes (default 20 MB)
    @Value("${media.max-file-size-bytes:20971520}")
    private long maxFileSizeBytes;

    @Value("${media.upload-dir:uploads}")
    private String uploadDir;

    @Autowired
    public MediaService(MediaRepository mediaRepository) {
        this.mediaRepository = mediaRepository;
    }

    // Save uploaded file into DB as Media entity with size validation
    public void saveMedia(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Failed to upload empty file.");
        }

        long size = file.getSize();
        if (size > maxFileSizeBytes) {
            throw new ResponseStatusException(HttpStatus.PAYLOAD_TOO_LARGE, "File too large. Max allowed: " + maxFileSizeBytes + " bytes");
        }

        // Save file to disk and persist only the file path to avoid DB BLOB truncation issues
        Path uploadDirPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(uploadDirPath);

        // Create a unique filename to avoid collisions
        String originalFilename = file.getOriginalFilename();
        String ext = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            ext = originalFilename.substring(originalFilename.lastIndexOf('.'));
        }
        String storedFileName = UUID.randomUUID().toString() + ext;
        Path targetLocation = uploadDirPath.resolve(storedFileName);

        // Copy file to the target location
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        // Use an empty byte[] for the data column to satisfy existing DB NOT NULL constraint
        Media media = new Media(file.getOriginalFilename(), file.getContentType(), new byte[0], targetLocation.toString(), LocalDateTime.now());
        mediaRepository.save(media);
    }

    public Media getMediaById(Long id) {
        return mediaRepository.findById(id).orElse(null);
    }
}