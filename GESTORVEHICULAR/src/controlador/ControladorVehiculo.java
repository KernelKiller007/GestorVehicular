/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

/**
 *
 * @author maris
 */
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;
import modelo.Vehiculo;

public class ControladorVehiculo {
    private List<Vehiculo> vehiculos;
    private DefaultTableModel modeloTabla;
    
    public ControladorVehiculo() {
        vehiculos = new ArrayList<>();
    }
    
    public List<Vehiculo> getTodosVehiculos() {
    return new ArrayList<>(vehiculos); // Retorna una copia para evitar modificaciones externas
}
    public void setModeloTabla(DefaultTableModel modeloTabla) {
        this.modeloTabla = modeloTabla;
    }
    
    public void agregarVehiculo(Vehiculo vehiculo) throws IllegalArgumentException {
    // Validar que no existan placas duplicadas
    for (Vehiculo v : vehiculos) {
        if (v.getPlacas().equalsIgnoreCase(vehiculo.getPlacas())) {
            throw new IllegalArgumentException("Ya existe un vehículo con estas placas");
        }
    }
    
    // Validar año razonable (entre 1900 y año actual + 1)
    int añoActual = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
    if (vehiculo.getAñoFabricacion() < 1900 || vehiculo.getAñoFabricacion() > (añoActual + 1)) {
        throw new IllegalArgumentException("Año de fabricación no válido");
    }
    
    // Validar número de puertas
    if (vehiculo.getNumeroPuertas() <= 0 || vehiculo.getNumeroPuertas() > 6) {
        throw new IllegalArgumentException("Número de puertas no válido");
    }
    
    vehiculos.add(vehiculo);
    actualizarTabla();
}
    
    public void eliminarVehiculo(int indice) {
        if (indice >= 0 && indice < vehiculos.size()) {
            vehiculos.remove(indice);
            actualizarTabla();
        }
    }
    
    public void modificarVehiculo(int indice, Vehiculo vehiculo) {
        if (indice >= 0 && indice < vehiculos.size()) {
            vehiculos.set(indice, vehiculo);
            actualizarTabla();
        }
    }
    
    public Vehiculo obtenerVehiculo(int indice) {
        if (indice >= 0 && indice < vehiculos.size()) {
            return vehiculos.get(indice);
        }
        return null;
    }
    
    public Vehiculo buscarPorPlacas(String placas) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlacas().equalsIgnoreCase(placas)) {
                return v;
            }
        }
        return null;
    }
    
    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Vehiculo v : vehiculos) {
            modeloTabla.addRow(new Object[]{
                v.getModelo(),
                v.getPlacas(),
                v.getMarca(),
                v.getAñoFabricacion(),
                v.getTipoMotor(),
                v.getNumeroPuertas(),
                v.getEdicion(),
                v.getFechaRegistroFormateada()
            });
        }
    }
    
    public ImageIcon generarQR(String texto, int width, int height) {
        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(texto, BarcodeFormat.QR_CODE, width, height);
            
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    image.setRGB(x, y, bitMatrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF);
                }
            }
            
            return new ImageIcon(image);
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }
}

