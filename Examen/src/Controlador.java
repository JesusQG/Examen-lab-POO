import javax.swing.*;
import java.awt.event.*;
import java.util.HashMap;

public class Controlador {
    private Ventana vista;
    private HashMap<String, Vehiculo> vehiculos;

    public Controlador(Ventana v) {
        this.vista = v;
        this.vehiculos = new HashMap<>();

        // Evento para crear vehículo
        vista.btnCrear.addActionListener(e -> crearVehiculo());

        // Evento para borrar vehículo
        vista.btnBorrar.addActionListener(e -> borrarVehiculo());

        // Evento para seleccionar de la lista
        vista.listaVehiculos.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarDescripcion();
            }
        });

        // Evento para cambiar tipo de vehículo (actualiza label)
        ActionListener cambioTipo = e -> actualizarLabelVelocidad();
        vista.rbAvion.addActionListener(cambioTipo);
        vista.rbBarco.addActionListener(cambioTipo);
        vista.rbCarro.addActionListener(cambioTipo);
    }

    private void crearVehiculo() {
        try {
            // Validar campos vacíos
            if (vista.txtNombre.getText().trim().isEmpty() ||
                    vista.txtModelo.getText().trim().isEmpty() ||
                    vista.txtColor.getText().trim().isEmpty() ||
                    vista.txtMarca.getText().trim().isEmpty() ||
                    vista.txtCapacidad.getText().trim().isEmpty() ||
                    vista.txtVelocidad.getText().trim().isEmpty() ||
                    vista.txtAnio.getText().trim().isEmpty() ||
                    vista.txtPrecio.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                        "Por favor, complete todos los campos.",
                        "Campos Incompletos",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Obtener datos de los campos
            String nombre = vista.txtNombre.getText().trim();
            String modelo = vista.txtModelo.getText().trim();
            String color = vista.txtColor.getText().trim();
            String marca = vista.txtMarca.getText().trim();

            int capacidad = Integer.parseInt(vista.txtCapacidad.getText().trim());
            double velocidad = Double.parseDouble(vista.txtVelocidad.getText().trim());
            int anio = Integer.parseInt(vista.txtAnio.getText().trim());
            double precio = Double.parseDouble(vista.txtPrecio.getText().trim());

            // Validar valores positivos
            if (capacidad <= 0 || velocidad <= 0 || anio <= 1900 || precio <= 0) {
                throw new NumberFormatException();
            }

            // Verificar si ya existe un vehículo con ese nombre
            if (vehiculos.containsKey(nombre)) {
                JOptionPane.showMessageDialog(vista,
                        "Ya existe un vehículo con ese nombre.",
                        "Nombre Duplicado",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Crear el vehículo según el tipo seleccionado
            Vehiculo vehiculo;

            if (vista.rbAvion.isSelected()) {
                vehiculo = new Avion(nombre, modelo, color, marca, capacidad, velocidad, anio, precio);
            } else if (vista.rbBarco.isSelected()) {
                vehiculo = new Barco(nombre, modelo, color, marca, capacidad, velocidad, anio, precio);
            } else {
                vehiculo = new Carro(nombre, modelo, color, marca, capacidad, velocidad, anio, precio);
            }

            // Agregar al HashMap y a la lista
            vehiculos.put(nombre, vehiculo);
            vista.modeloLista.addElement(nombre);

            // Mostrar descripción
            vista.descripcion.setText(vehiculo.getDescripcion());

            // Limpiar campos
            limpiarCampos();

            JOptionPane.showMessageDialog(vista,
                    "Vehículo creado exitosamente!",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista,
                    "Por favor, ingrese valores numéricos válidos:\n" +
                            "- Capacidad: número entero positivo\n" +
                            "- Velocidad: número positivo\n" +
                            "- Año: mayor a 1900\n" +
                            "- Precio: número positivo",
                    "Error en Datos",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void borrarVehiculo() {
        String seleccionado = vista.listaVehiculos.getSelectedValue();

        if (seleccionado != null) {
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Está seguro de borrar el vehículo: " + seleccionado + "?",
                    "Confirmar Borrado",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                vehiculos.remove(seleccionado);
                vista.modeloLista.removeElement(seleccionado);
                vista.descripcion.setText("");
                JOptionPane.showMessageDialog(vista,
                        "Vehículo borrado exitosamente.",
                        "Borrado Completado",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(vista,
                    "Por favor, seleccione un vehículo de la lista para borrar.",
                    "Ningún Vehículo Seleccionado",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void mostrarDescripcion() {
        String seleccionado = vista.listaVehiculos.getSelectedValue();

        if (seleccionado != null && vehiculos.containsKey(seleccionado)) {
            vista.descripcion.setText(vehiculos.get(seleccionado).getDescripcion());
        }
    }

    private void actualizarLabelVelocidad() {
        if (vista.rbAvion.isSelected()) {
            vista.lblVelocidad.setText("Velocidad Max (km/h):");
        } else if (vista.rbBarco.isSelected()) {
            vista.lblVelocidad.setText("Velocidad Max (nudos):");
        } else {
            vista.lblVelocidad.setText("Velocidad Max (km/h):");
        }
    }

    private void limpiarCampos() {
        vista.txtNombre.setText("");
        vista.txtModelo.setText("");
        vista.txtColor.setText("");
        vista.txtMarca.setText("");
        vista.txtCapacidad.setText("");
        vista.txtVelocidad.setText("");
        vista.txtAnio.setText("");
        vista.txtPrecio.setText("");
        vista.txtNombre.requestFocus();
    }
}