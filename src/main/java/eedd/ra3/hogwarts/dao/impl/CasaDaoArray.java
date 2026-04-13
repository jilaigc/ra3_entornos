package eedd.ra3.hogwarts.dao.impl;

import java.util.ArrayList;
import java.util.List;
import eedd.ra3.hogwarts.dao.ICasaDAO;
import eedd.ra3.hogwarts.vo.Casa;

public class CasaDaoArray implements ICasaDAO {

    private List<Casa> listaCasas;

    public CasaDaoArray() {
        listaCasas = new ArrayList<>();
        listaCasas.add(new Casa(1, "Gryffindor"));
        listaCasas.add(new Casa(2, "Slytherin"));
        listaCasas.add(new Casa(3, "Ravenclaw"));
        listaCasas.add(new Casa(4, "Hufflepuff"));
    }

    @Override
    public Casa obtenerCasaPorID(int identificador) {
        for (Casa casaLista : listaCasas) {
            if (casaLista.getIdentificador() == identificador) {
                return casaLista;
            }
        }
        return null;
    }

    @Override
    public Casa actualizarCasa(Casa casa) {
        for (int i = 0; i < listaCasas.size(); i++) {
            if (listaCasas.get(i).getIdentificador() == casa.getIdentificador()) {
                listaCasas.set(i, casa);
                return casa;
            }
        }
        return null;
    }

    @Override
    public Casa crearCasa(Casa casa) {
        listaCasas.add(casa);
        return casa;
    }

    @Override
    public void borrarCasa(Casa casa) {
        listaCasas.removeIf(c -> c.getIdentificador() == casa.getIdentificador());
    }

    @Override
    public List<Casa> obtenerListaCasas() {
        return new ArrayList<>(listaCasas);
    }

    @Override
    public Casa obtenerCasaPorNombre(String nombre) {
        for (Casa casa : listaCasas) {
            if (casa.getNombre().equalsIgnoreCase(nombre)) { 
                return casa;
            }
        }
        return null; 
    }
}