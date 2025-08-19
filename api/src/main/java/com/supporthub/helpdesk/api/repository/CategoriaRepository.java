package com.supporthub.helpdesk.api.repository;

import com.supporthub.helpdesk.api.modelo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
