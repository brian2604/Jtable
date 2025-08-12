package principal;

import java.util.ArrayList;

import dao.PersonaDAO;
import ventanas.Interfaz;
import vo.PersonaVo;

public class Coordinador {
	private PersonaDAO personaDAO;
	private Interfaz miInterfaz;
	
	public void setPersonaDAO(PersonaDAO personaDAO) {
		this.personaDAO=personaDAO;
	}
	
	public void setInterfaz(Interfaz miInterfaz) {
		this.miInterfaz=miInterfaz;
	}
	
	public String registrarUsuario(PersonaVo miPersonaVo) {
		return personaDAO.registrarUsuario(miPersonaVo);
	}
	
	public ArrayList<PersonaVo>consultarListaPersonas(){
		return personaDAO.consultarListaPersonas();
	}
	
	public String eliminarPersona(String documento) {
		return personaDAO.eliminarPersona(documento);
	}
}