package conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexion {
	
	private Connection conn=null;
	
	public static Conexion instancia; 
	
	private Conexion() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Properties proper= new Properties();
			
			InputStream input=getClass().getClassLoader().getResourceAsStream("config.properties");
			
			if(input==null) {
				System.err.println("No se encontro el archivo config.properties ");
				return;
			}
			
			proper.load(input);
			
			String url=proper.getProperty("db.url");
			String usuario=proper.getProperty("db.usuario");
			String password=proper.getProperty("db.password");
			
			conn=DriverManager.getConnection(url,usuario,password);
			if(conn==null) {
				System.err.println("Conexion fallida o la BD: ");
			}
		}catch(ClassNotFoundException e){
			System.err.println("ocurre una ClassNotFoundException: "+e.getMessage());
		}catch(SQLException e) {
			System.err.println("ocurre una SQLException: "+e.getMessage());
		}catch(IOException e) {
			System.err.println("error al leer archivo de configuracion"+e.getMessage());
		}		
	}
	
	public static Conexion getInstance() {
		if(instancia==null) {
			instancia=new Conexion();
		}
		return instancia;
	}
	
	public Connection getConnection(){
		return conn;
	}
	
	public void desconectar(){
		if(conn!=null) {
			try {
				conn.close();
			}catch(SQLException e) {
				System.err.println("error al cerrar la conexion:"+e.getMessage());
			}
		}
	}
}