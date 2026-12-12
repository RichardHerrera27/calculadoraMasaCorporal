package com.mycompany.calculadoraindicemc.dao.impl;

import com.mycompany.calculadoraindicemc.dao.RegistroIMCDAO;
import com.mycompany.calculadoraindicemc.model.RegistroIMC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroIMCDAOImpl implements RegistroIMCDAO {

    private final List<RegistroIMC> registros = new ArrayList<>();

    @Override
    public void guardar(RegistroIMC registro) {
        if (registro != null) {
            registros.add(registro);
        }
    }

    @Override
    public List<RegistroIMC> listarTodos() {
        return Collections.unmodifiableList(registros);
    }

    @Override
    public void eliminar(RegistroIMC registro) {
        registros.remove(registro);
    }
}
