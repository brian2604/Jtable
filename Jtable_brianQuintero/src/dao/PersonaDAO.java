package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import conexion.Conexion;
import vo.PersonaVo;

public class PersonaDAO {
	public String registrarUsuario(PersonaVo miPersonaVo) {
		String resultado="";
		
		Connection connection=null;
		Conexion conexion=Conexion.getInstance();
		PreparedStatement preStatement=null;
		
		connection=conexion.getConnection();
		String consulta="INSERT INTO persona(documento,nombre,direccion,telefono)"+"VALUES (?,?,?,?)";
		
		try {
			preStatement=connection.prepareStatement(consulta);
			preStatement.setString(1,miPersonaVo.getDocumento());
			preStatement.setString(2,miPersonaVo.getNombre());
			preStatement.setString(3,miPersonaVo.getDireccion());
			preStatement.setString(4,miPersonaVo.getTelefono());
			preStatement.execute();
			
			resultado="ok";
		} catch(SQLException e) {
			System.err.println("No se pudo registrar el dato: "+e.getMessage());
			resultado="No se pudo registrar el dato: "+e.getMessage();
		}
		
		return resultado;
	}
	
	public ArrayList<PersonaVo> consultarListaPersonas(){
		ArrayList<PersonaVo> listaPersona=new ArrayList<PersonaVo>();
		Connection connection=null;
		Conexion miConexion= Conexion.getInstance();
		PreparedStatement statement=null;
		ResultSet result=null;
		
		PersonaVo miPersona=null;
		connection=miConexion.getConnection();
		String consulta="SELECT * FROM persona";
		
		try {
			statement=connection.prepareStatement(consulta);
			result=statement.executeQuery();
			
			while(result.next()==true) {
				miPersona=new PersonaVo();
				miPersona.setDocumento(result.getString("documento"));
				miPersona.setNombre(result.getString("nombre"));
				miPersona.setDireccion(result.getString("direccion"));
				miPersona.setTelefono(result.getString("telefono"));
				
				listaPersona.add(miPersona);
			}

		}catch (SQLException e) {
			System.err.println("Error en la consulta del usuario: "+e.getMessage());
		}
		
		return listaPersona;	
	}
	
	public String eliminarPersona(String documento){
	    String resultado="";

	    Conexion conexion = Conexion.getInstance();
	    Connection connection = conexion.getConnection();

	    if (connection == null) {
	        return "Error: No hay conexión a la base de datos";
	    }

	    String consulta="DELETE FROM persona WHERE documento = ?";

	    try (PreparedStatement statement = connection.prepareStatement(consulta)) {
	        statement.setString(1, documento);

	        int filas = statement.executeUpdate();

	        if(filas > 0) {
	            resultado = "ok";
	        } else {
	            resultado = "No se encontró la persona a eliminar";
	        }

	    } catch(SQLException e) {
	        resultado = "Error eliminando persona: " + e.getMessage();
	        System.err.println(resultado);
	    }

	    return resultado;
	}
}