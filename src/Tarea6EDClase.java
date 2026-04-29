/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Raymar
 */
public class Tarea6EDClase {
    private static final double DESCUENTO_FIJO = 5;
    
        public void aplicarDescuento(double precioProducto, int cantidadProductos){
        double totalPagar;
        
            if(cantidadProductos > 3){
                precioProducto -= DESCUENTO_FIJO; 
              } 
            if(cantidadProductos !=0){
                  totalPagar = precioProducto * 0.8;
                  mostrarResultado(totalPagar);
                    
            }else{
                  totalPagar = precioProducto * 0.95;
                  mostrarResultado(totalPagar);
              }
            }
        

    private void mostrarResultado(double totalPagar) {
        System.out.println("El total a pagar es: " + totalPagar);
        System.out.println("Enviado");
    }
}
