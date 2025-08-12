package ventanas;



import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JSeparator;
import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import principal.Coordinador;
import vo.PersonaVo;

public class Interfaz extends JFrame implements ActionListener{
	Coordinador miCoordinador;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JTextField nombre;
	private JTextField txtDireccion;
	private JTextField txtDocumento;
	private JTextField txtTelefono;
	private JLabel lblNombre;
	private JLabel lblDireccion;
	private JLabel lblDocumento;
	private JLabel lblTelefono;
	private JSeparator separador;
	
	private JLabel lblComboPers;
	private JLabel lblListaPersonas;
	private JLabel lblSeleccion;
	
	private JButton btnRegistrar;
	private JButton btnEliminar;
	private JButton btnConsulPersonas;
	private JComboBox <String> comboPersona;
	private JScrollPane miBarra1;
	private JTable tablaNombres;
	private JButton btnLimpiar;
	
	public void setCoordinador(Coordinador miCoordinador) {
		this.miCoordinador=miCoordinador;
	}

	public Interfaz() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 611, 486);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(206, 206, 206));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNombre.setBounds(24, 69, 56, 24);
		contentPane.add(lblNombre);
		
		lblNewLabel = new JLabel("Gestionar Personas");
		lblNewLabel.setForeground(new Color(0, 128, 255));
		lblNewLabel.setBackground(new Color(255, 255, 255));
		lblNewLabel.setBounds(197, 12, 189, 24);
		lblNewLabel.setFont(new Font("Franklin Gothic Medium", Font.BOLD, 20));
		contentPane.add(lblNewLabel);
		
		lblDireccion = new JLabel("Direccion");
		lblDireccion.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblDireccion.setBounds(24, 120, 56, 24);
		contentPane.add(lblDireccion);
		
		lblDocumento = new JLabel("Documento");
		lblDocumento.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblDocumento.setBounds(349, 69, 73, 24);
		contentPane.add(lblDocumento);
		
		lblTelefono = new JLabel("Telefono");
		lblTelefono.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblTelefono.setBounds(349, 120, 73, 24);
		contentPane.add(lblTelefono);
		
		nombre = new JTextField();
		nombre.setBounds(94, 71, 225, 20);
		contentPane.add(nombre);
		nombre.setColumns(10);
		
		txtDireccion = new JTextField();
		txtDireccion.setColumns(10);
		txtDireccion.setBounds(94, 122, 225, 20);
		contentPane.add(txtDireccion);
		
		txtDocumento = new JTextField();
		txtDocumento.setColumns(10);
		txtDocumento.setBounds(432, 71, 139, 20);
		contentPane.add(txtDocumento);
		
		txtTelefono = new JTextField();
		txtTelefono.setColumns(10);
		txtTelefono.setBounds(432, 122, 139, 20);
		contentPane.add(txtTelefono);
		
		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnRegistrar.setBounds(307, 200, 139, 33);
		btnRegistrar.addActionListener(this);
		contentPane.add(btnRegistrar);
		
		lblComboPers = new JLabel("Combo Personas");
		lblComboPers.setForeground(new Color(0, 128, 255));
		lblComboPers.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblComboPers.setBounds(24, 256, 99, 24);
		contentPane.add(lblComboPers);
		
		lblListaPersonas = new JLabel("Lista Personas");
		lblListaPersonas.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblListaPersonas.setBounds(24, 312, 87, 24);
		contentPane.add(lblListaPersonas);
		
		separador = new JSeparator();
		separador.setForeground(new Color(0, 0, 0));
		separador.setBounds(10, 244, 575, 12);
		contentPane.add(separador);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnEliminar.setBounds(24, 200, 120, 33);
		btnEliminar.addActionListener(this);
		contentPane.add(btnEliminar);
		
		btnConsulPersonas = new JButton("Consultar");
		btnConsulPersonas.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnConsulPersonas.setBounds(150, 200, 150, 33);
		btnConsulPersonas.addActionListener(this);
		contentPane.add(btnConsulPersonas);
		
		comboPersona = new JComboBox<String>();
		comboPersona.setModel(new DefaultComboBoxModel<String>(new String[]{"Seleccione"}));
		comboPersona.setSelectedIndex(0);
		comboPersona.setBounds(133, 257, 186, 22);
		comboPersona.addActionListener(this);
		contentPane.add(comboPersona);
		
		miBarra1 = new JScrollPane();
		miBarra1.setBounds(23, 347, 550, 90);
		contentPane.add(miBarra1);
		
		tablaNombres = new JTable();
		tablaNombres.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null},
			},
			new String[] {
				"Documento", "Nombre", "Direccion", "Telefono"
			}
		));
		miBarra1.setViewportView(tablaNombres);
		
		lblSeleccion = new JLabel("Seleccion");
		lblSeleccion.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblSeleccion.setBounds(329, 256, 200, 24);
		contentPane.add(lblSeleccion);
		
		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnLimpiar.setBounds(475, 201, 100, 33);
		btnLimpiar.addActionListener(this);
		contentPane.add(btnLimpiar);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==comboPersona) {
			if(comboPersona.getSelectedItem()!=null) {
				if(comboPersona.getSelectedIndex()!=0) {
					lblSeleccion.setText(comboPersona.getSelectedItem().toString());
				}else {
					lblSeleccion.setText("");
					}
				}
			}
		
		if(e.getSource()==btnEliminar) {
			if(!comboPersona.getSelectedItem().equals("Seleccione")) {
				String documento=comboPersona.getSelectedItem().toString().split("-")[0].trim();
				miCoordinador.eliminarPersona(documento);
			}else {
				JOptionPane.showMessageDialog(null, "Seleccione la persona que desea eliminar");
			}
			cargarRegistros();
			
		} else if(e.getSource()==btnRegistrar) {
			registrarUsuario();
			cargarRegistros();
		} else if(e.getSource()==btnConsulPersonas) {
			ArrayList<PersonaVo>listaPersonas=miCoordinador.consultarListaPersonas();
			llenarCombo(listaPersonas);
			llenarTabla(listaPersonas);
			
		} else if(e.getSource()==btnLimpiar) {
			limpiarCampos();
		}
	}
	
	public void registrarUsuario() {
		PersonaVo miPersonaVo = new PersonaVo();
		miPersonaVo.setDocumento(txtDocumento.getText());
		miPersonaVo.setNombre(nombre.getText());
		miPersonaVo.setDireccion(txtDireccion.getText());
		miPersonaVo.setTelefono(txtTelefono.getText());
		
		miCoordinador.registrarUsuario(miPersonaVo);
	}
	
	public void cargarRegistros() {
		ArrayList<PersonaVo> listaPersonas=miCoordinador.consultarListaPersonas();
		llenarCombo(listaPersonas);
		llenarTabla(listaPersonas);
	}
	
	private void llenarCombo(ArrayList<PersonaVo>listaPersonas) {
		comboPersona.removeAllItems();
		comboPersona.addItem("Seleccione");
		String item="";
		for(int i=0;i<listaPersonas.size();i++) {
			item=listaPersonas.get(i).getDocumento()+"-"+listaPersonas.get(i).getNombre();
			comboPersona.addItem(item);
		}
	}
	
	private void llenarTabla(ArrayList<PersonaVo>listaPersonas) {
		String titulos[]= {"Documento","Nombre","Direccion","Telefono"};
		
		String informacion[][]=new String[listaPersonas.size()][4];
		
		for(int x=0;x<informacion.length;x++) {
			informacion[x][0]=listaPersonas.get(x).getDocumento()+"";
			informacion[x][1]=listaPersonas.get(x).getNombre()+"";
			informacion[x][2]=listaPersonas.get(x).getDireccion()+"";
			informacion[x][3]=listaPersonas.get(x).getTelefono()+"";
		}
		
		tablaNombres=new JTable(informacion,titulos);
		
		int[]anchos= {20,100,100,10};
		for(int i=0;i<tablaNombres.getColumnCount();i++) {
			tablaNombres.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
		}
		miBarra1.setViewportView(tablaNombres);
	}
	
	private void limpiarCampos() {
		txtDocumento.setText("");
		nombre.setText("");
		txtDireccion.setText("");
		txtTelefono.setText("");
	}
}