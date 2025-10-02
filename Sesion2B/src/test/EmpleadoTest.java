package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Sesion2B.Empleado;
import Sesion2B.Empleado.TipoEmpleado;

class EmpleadoTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}
	
	@Test
	void testCalculadoraNominaBruta_Vendedor() {
		Empleado e = new Empleado();
		assertEquals(2000, e.calculadoraNominaBruta(TipoEmpleado.Vendedor, 500, 0)); //Sin extras y sin prima
		assertEquals(2100, e.calculadoraNominaBruta(TipoEmpleado.Vendedor, 1200, 0)); //Sin extras con prima
		assertEquals(2230, e.calculadoraNominaBruta(TipoEmpleado.Vendedor, 1600, 1)); //Con extras con prima
	}
	
	@Test
	void testCalculadoraNominaBruta_Encargado() {
		Empleado e = new Empleado();
		assertEquals(2500, e.calculadoraNominaBruta(TipoEmpleado.Encargado, 500, 0)); //Sin extras y sin prima
		assertEquals(2600, e.calculadoraNominaBruta(TipoEmpleado.Encargado, 1200, 0)); //Sin extras con prima
		assertEquals(2730, e.calculadoraNominaBruta(TipoEmpleado.Encargado, 1600, 1)); //Con extras con prima
	}

	@Test
	void calculadoraNominaNeta() {
		Empleado e = new Empleado();
		assertEquals(2000, e.calculadoraNominaNeta(2000)); //Sin retencion
		assertEquals(1870, e.calculadoraNominaNeta(2200)); //Retencion del 15
		assertEquals(2132, e.calculadoraNominaNeta(2600)); //Retencion del 18
	}
}
