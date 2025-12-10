package com.parametros.extremos.tourismadmin.repository;

import com.parametros.extremos.tourismadmin.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
}