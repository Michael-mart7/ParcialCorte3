package com.crudsabado.app.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.crudsabado.app.entidades.Agenda;

public interface RepositorioAgenda extends JpaRepository<Agenda, Long> {

}
