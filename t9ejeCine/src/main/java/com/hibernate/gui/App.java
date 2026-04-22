package com.hibernate.gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import com.hibernate.dao.PeliculaDAO;
import com.hibernate.dao.ActorDAO;
import com.hibernate.model.Actor;
import com.hibernate.model.Pelicula;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class App {

	private JFrame frame;
	private JTextField textField;
	private JTextField textNombre;
	private JTextField textEdad;
	private JTable table;
	private JLabel lblConteoActores; 

	PeliculaDAO rt = new PeliculaDAO();
	ActorDAO sd = new ActorDAO();
	Pelicula p = new Pelicula();
	Actor a = new Actor();

	private JTable tablePelicula;
	private JTextField textIdP;
	private JTextField textFieldTitulo;
	private JTextField textFieldTiempo;
	
	private boolean validarPelicula() {

	    String nombre = textFieldTitulo.getText();
	    String tiempoTexto = textFieldTiempo.getText();

	    // VACÍOS
	    if (nombre.isEmpty() || tiempoTexto.isEmpty()) {
	        JOptionPane.showMessageDialog(null, "No dejes campos vacíos");
	        return false;
	    }

	    // SOLO LETRAS
	    if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
	        JOptionPane.showMessageDialog(null, "El título solo puede tener letras");
	        return false;
	    }

	    // SOLO NÚMEROS
	    if (!tiempoTexto.matches("\\d+")) {
	        JOptionPane.showMessageDialog(null, "El tiempo debe ser numérico");
	        return false;
	    }

	    int tiempo = Integer.parseInt(tiempoTexto);

	    // RANGO
	    if (tiempo <= 0 || tiempo > 500) {
	        JOptionPane.showMessageDialog(null, "Duración entre 1 y 500 minutos");
	        return false;
	    }

	    return true;
	}
	private boolean validarActor() {

	    String nombre = textNombre.getText();
	    String edadTexto = textEdad.getText();

	    // VACÍOS
	    if (nombre.isEmpty() || edadTexto.isEmpty()) {
	        JOptionPane.showMessageDialog(null, "No dejes campos vacíos");
	        return false;
	    }

	    // SOLO LETRAS
	    if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
	        JOptionPane.showMessageDialog(null, "El nombre solo puede tener letras");
	        return false;
	    }

	    // SOLO NÚMEROS
	    if (!edadTexto.matches("\\d+")) {
	        JOptionPane.showMessageDialog(null, "La edad debe ser numérica");
	        return false;
	    }

	    int edad = Integer.parseInt(edadTexto);

	    // RANGO
	    if (edad < 0 || edad > 100) {
	        JOptionPane.showMessageDialog(null, "Edad entre 0 y 100");
	        return false;
	    }

	    return true;
	}
	
	private void mostrarTablaActor() {
		DefaultTableModel model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Nombre");
		model.addColumn("Calorias");

		try {

			List<Actor> ls = sd.selectAllActores();
			;

			for (int i = 0; i < ls.size(); i++) {
				Object[] row = new Object[3];

				row[0] = ls.get(i).getId();
				row[1] = ls.get(i).getNombre();
				row[2] = ls.get(i).getEdad();

				model.addRow(row);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, ex.getMessage());
		}
		table.setModel(model);
	}

	private void mostrarTablaPelicula() {
		DefaultTableModel model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Nombre");
		model.addColumn("Tiempo");

		try {

			List<Pelicula> tr = rt.selectAllPeliculas();
			

			for (int i = 0; i < tr.size(); i++) {
				Object[] row = new Object[3];

				row[0] = tr.get(i).getId();
				row[1] = tr.get(i).getTitulo();
				row[2] = tr.get(i).getDuracion();

				model.addRow(row);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, ex.getMessage());
		}
		tablePelicula.setModel(model);
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					App window = new App();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public App() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
	
		frame = new JFrame();
		frame.setBounds(100, 100, 1198, 356);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblId = new JLabel("ID:");
		lblId.setBounds(38, 158, 60, 17);
		frame.getContentPane().add(lblId);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(38, 187, 60, 17);
		frame.getContentPane().add(lblNombre);

		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setBounds(38, 216, 124, 17);
		frame.getContentPane().add(lblEdad);

		textField = new JTextField();
		textField.setEditable(false);
		textField.setBounds(146, 156, 114, 21);
		frame.getContentPane().add(textField);
		textField.setColumns(10);

		textNombre = new JTextField();
		textNombre.setBounds(146, 185, 235, 21);
		frame.getContentPane().add(textNombre);
		textNombre.setColumns(10);

		textEdad = new JTextField();
		textEdad.setBounds(146, 214, 235, 21);
		frame.getContentPane().add(textEdad);
		textEdad.setColumns(10);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(38, 12, 383, 137);
		frame.getContentPane().add(scrollPane);
		
		JLabel lblConteoPeliculas_1 = new JLabel("");
		lblConteoPeliculas_1.setBounds(10, 256, 300, 17);
		frame.getContentPane().add(lblConteoPeliculas_1);

		// PARA CLICKAR Y QUE SE TE PONGA EN EL TEXTO
		table = new JTable();
		scrollPane.setViewportView(table);
		table.addMouseListener(new MouseAdapter() {
			

			public void mouseClicked(MouseEvent e) {
				int index = table.getSelectedRow();
				TableModel model = table.getModel();

				textField.setText(model.getValueAt(index, 0).toString());
				textNombre.setText(model.getValueAt(index, 1).toString());
				textEdad.setText(model.getValueAt(index, 2).toString());
				
				List<Pelicula> ls = rt.selectAllPeliculas();
		        if (ls != null) {
		            lblConteoPeliculas_1.setText("Peliculas de esta actor: " + ls.size());
		        }

			}
		});
		JButton btnAñadir = new JButton("Añadir");
		btnAñadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				String nombre = textNombre.getText();
				int edad = Integer.parseInt(textEdad.getText());
				validarActor();
				JOptionPane.showMessageDialog(null, "Actor creado");
				a = Actor.builder().nombre(nombre).edad(edad).build();
				sd.insertActor(a);
				mostrarTablaActor();
			}
		});
		btnAñadir.setBounds(38, 289, 105, 27);
		frame.getContentPane().add(btnAñadir);

		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int idBorrar = Integer.parseInt(textField.getText());
				validarActor();
				sd.deleteActor(idBorrar);
				mostrarTablaActor();
				JOptionPane.showMessageDialog(null, "Actor borrado");
			}
		});
		JButton btnMaxCal = new JButton("Max Edad");
		btnMaxCal.setBounds(38, 250, 130, 27); // Debajo de la tabla de la izquierda
		frame.getContentPane().add(btnMaxCal);

		btnMaxCal.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        Actor max = sd.obtenerMaxEdad();
		        if (max != null) {
		            JOptionPane.showMessageDialog(null, "El más mayor es: " + max.getNombre());
		        }
		    }
		});
		btnMaxCal.setBounds(261, 250, 120, 27);
		frame.getContentPane().add(btnMaxCal);
		btnBorrar.setBounds(146, 289, 105, 27);
		frame.getContentPane().add(btnBorrar);

		JButton btnAct = new JButton("Actualizar");
		btnAct.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int idAct = Integer.parseInt(textField.getText());
				String nombre = textNombre.getText();
				int edad = Integer.parseInt(textEdad.getText());
				validarActor();
				Actor a = sd.selectActorById(idAct);
				if (a != null) {
					a.setNombre(nombre);
					a.setEdad(edad);
					sd.updateActor(a);
					JOptionPane.showMessageDialog(null, "Actor actualizado");
				} else {
					System.out.println("Actor no encontrado");
				}
				mostrarTablaActor();

			}
		});
		btnAct.setBounds(261, 289, 105, 27);
		frame.getContentPane().add(btnAct);

		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(502, 12, 383, 137);
		frame.getContentPane().add(scrollPane_1);

		tablePelicula = new JTable();
		scrollPane_1.setViewportView(tablePelicula);
		tablePelicula.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				int index = tablePelicula.getSelectedRow();
				TableModel model = tablePelicula.getModel();

				textIdP.setText(model.getValueAt(index, 0).toString());
				textFieldTitulo.setText(model.getValueAt(index, 1).toString());
				textFieldTiempo.setText(model.getValueAt(index, 2).toString());

				List<Actor> ls = sd.selectAllActores();
		        if (ls != null) {
		            lblConteoActores.setText("Actores en esta pelicula: " + ls.size());
		        }
		    }
		});
		
		lblConteoActores = new JLabel("");
		lblConteoActores.setBounds(502, 260, 300, 17); // Posicionado debajo de la tabla de recetas
		frame.getContentPane().add(lblConteoActores); 

		JLabel lblId_1 = new JLabel("ID:");
		lblId_1.setBounds(500, 162, 60, 17);
		frame.getContentPane().add(lblId_1);

		textIdP = new JTextField();
		textIdP.setEditable(false);
		textIdP.setColumns(10);
		textIdP.setBounds(608, 160, 114, 21);
		frame.getContentPane().add(textIdP);

		JLabel lblNombre_1 = new JLabel("Nombre:");
		lblNombre_1.setBounds(500, 191, 60, 17);
		frame.getContentPane().add(lblNombre_1);

		textFieldTitulo = new JTextField();
		textFieldTitulo.setColumns(10);
		textFieldTitulo.setBounds(608, 189, 235, 21);
		frame.getContentPane().add(textFieldTitulo);

		JLabel lblTiempo = new JLabel("Tiempo:");
		lblTiempo.setBounds(500, 220, 124, 17);
		frame.getContentPane().add(lblTiempo);

		textFieldTiempo = new JTextField();
		textFieldTiempo.setColumns(10);
		textFieldTiempo.setBounds(608, 218, 235, 21);
		frame.getContentPane().add(textFieldTiempo);

		JButton btnAct_1 = new JButton("Actualizar");
		btnAct_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int idAct = Integer.parseInt(textIdP.getText());
				String nombre = textFieldTitulo.getText();
				int tiempo = Integer.parseInt(textFieldTiempo.getText());
				validarPelicula();
				Pelicula p = rt.selectPeliculaById(idAct);
				if (p != null) {
					p.setTitulo(nombre);
					p.setDuracion(tiempo);
					rt.updatePeliculas(p);
					JOptionPane.showMessageDialog(null, "Pelicula actualizado");
				} else {
					System.out.println("Pelicula no encontrada");
				}
				mostrarTablaPelicula();

			}
		});
		btnAct_1.setBounds(738, 289, 105, 27);
		frame.getContentPane().add(btnAct_1);

		JButton btnBorrar_1 = new JButton("Borrar");
		btnBorrar_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int idBorrar = Integer.parseInt(textIdP.getText());
				validarPelicula();
				rt.deletePeliculas(idBorrar);
				mostrarTablaPelicula();
				JOptionPane.showMessageDialog(null, "Pelicula borrado");
			}

		});
		btnBorrar_1.setBounds(623, 289, 105, 27);
		frame.getContentPane().add(btnBorrar_1);

		JButton btnAñadir_1 = new JButton("Añadir");
		btnAñadir_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				String nombre = textFieldTitulo.getText();
				int tiempo = Integer.parseInt(textFieldTiempo.getText());
				validarPelicula();

				JOptionPane.showMessageDialog(null, "Pelicula creada");
				p = Pelicula.builder().titulo(nombre).duracion(tiempo).build();
				rt.insertPeliculas(p);
				mostrarTablaPelicula();
			}

		});
		btnAñadir_1.setBounds(515, 289, 105, 27);
		frame.getContentPane().add(btnAñadir_1);
		
		JButton btnMaxLarga = new JButton("Max Larga");
		btnMaxLarga.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				   Pelicula max = rt.obtenerMaxDuracion();
			        if (max != null) {
			            JOptionPane.showMessageDialog(null, "El más largo es: " + max.getTitulo());
			        }
			    }
			});
		btnMaxLarga.setBounds(765, 252, 120, 27);
		frame.getContentPane().add(btnMaxLarga);
		
		

		mostrarTablaActor();
		mostrarTablaPelicula();
	}
}
