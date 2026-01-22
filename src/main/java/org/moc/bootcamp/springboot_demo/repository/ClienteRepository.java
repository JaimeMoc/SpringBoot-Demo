package org.moc.bootcamp.springboot_demo.repository;

import org.moc.bootcamp.springboot_demo.model.Cliente;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ClienteRepository extends CrudRepository<Cliente, Long> {

    Cliente findById(long id);

    List<Cliente> findByApellido(String apellido);
}
