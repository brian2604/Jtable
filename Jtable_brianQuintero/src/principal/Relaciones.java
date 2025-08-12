package principal;

import dao.PersonaDAO;
import ventanas.Interfaz;

public class Relaciones {
	
	public void iniciar(){
		Interfaz miInterfaz=new Interfaz();
		Coordinador miCoordinador=new Coordinador();
		PersonaDAO miPersonaDAO=new PersonaDAO();
		
		miInterfaz.setCoordinador(miCoordinador);
		
		miCoordinador.setInterfaz(miInterfaz);
		miCoordinador.setPersonaDAO(miPersonaDAO);
		
		miInterfaz.setVisible(true);
	}
}