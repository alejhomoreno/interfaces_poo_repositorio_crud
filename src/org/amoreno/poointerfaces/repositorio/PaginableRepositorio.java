package org.amoreno.poointerfaces.repositorio;

import org.amoreno.poointerfaces.modelo.Cliente;

import java.util.List;

public interface Paginable {
    List<Cliente> listar (int desde, int hasta);
}
