package eedd_examen_ra3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Imports de las clases del proyecto
import eedd.ra3.hogwarts.dao.impl.CasaDaoArray;
import eedd.ra3.hogwarts.vo.Casa;

class CasaDaoArrayTest {

    private CasaDaoArray dao;

    @BeforeEach
    void setUp() {
        // Inicialización necesaria para que 'dao' no sea null
        dao = new CasaDaoArray();
    }

    @Test
    void testObtenerCasaPorNombre_Existe() {
        // Caso: El nombre existe exactamente igual [cite: 153]
        Casa resultado = dao.obtenerCasaPorNombre("Gryffindor");
        assertNotNull(resultado, "Debería encontrar la casa Gryffindor");
        assertEquals("Gryffindor", resultado.getNombre());
    }

    @Test
    void testObtenerCasaPorNombre_CaseInsensitive() {
        // Caso: El nombre existe pero en minúsculas [cite: 154]
        Casa resultado = dao.obtenerCasaPorNombre("gryffindor");
        assertNotNull(resultado, "Debería encontrarla aunque esté en minúsculas");
        assertEquals("Gryffindor", resultado.getNombre());
    }

    @Test
    void testObtenerCasaPorNombre_NoExiste() {
        // Caso: El nombre no corresponde a ninguna casa [cite: 155]
        Casa resultado = dao.obtenerCasaPorNombre("Hogwarts Express");
        assertNull(resultado, "Debe devolver null para nombres que no existen");
    }
}