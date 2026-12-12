package com.mycompany.calculadoraindicemc.dao;

import com.mycompany.calculadoraindicemc.model.RegistroIMC;
import java.util.List;

public interface RegistroIMCDAO {

    void guardar(RegistroIMC registro);

    List<RegistroIMC> listarTodos();

    void eliminar(RegistroIMC registro);
}
