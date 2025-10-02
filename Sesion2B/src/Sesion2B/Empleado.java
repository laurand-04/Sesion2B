package Sesion2B;

public class Empleado {
	
	public enum TipoEmpleado{Vendedor,Encargado}
	float salariobase = 0;
	float primas = 0;
	float extras = 0;
	
	public float calculadoraNominaBruta(TipoEmpleado tipo, float ventaMes, float horasExtras) {
		//determinar salario base
		if (tipo==TipoEmpleado.Encargado) {
			salariobase = 2500;
		}else if(tipo==TipoEmpleado.Vendedor) {
			salariobase = 2000;
		}
		
		//determinar las primas
		if(ventaMes >= 1500) {
			primas = 200;
		}else if(ventaMes >= 1000) {
			primas = 100;
		}
		
		//determinar extras
		extras = horasExtras * 30;
		
		return salariobase + primas + extras;
	}
	
	public float calculadoraNominaNeta(float nominaBruta) {
		
		if (nominaBruta < 2100)
			return nominaBruta;
		else if(nominaBruta >= 2100 && nominaBruta<2500)
			return (float)0.85*nominaBruta;
		else
			return (float)0.82*nominaBruta;
	}
}
