/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.umb.distribuidos.academico.domain;

import java.util.List;
import org.springframework.data.repository.Repository;

/**
 *
 * @author 
 */
public interface PersonaRepository extends Repository<Persona, Integer> {

    List<Persona> findAll();

    Persona findById(int id);

    Persona save(Persona p);

    void delete(Persona p);
}
