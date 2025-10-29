package edu.unl.cc.j.practica.cerradura.main;
import edu.unl.cc.j.practica.cerradura.electronica.CerraduraElectronica;
import java.util.Scanner;
/**
 * @author Cristian Guaman
 */
public class Ejecutor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CerraduraElectronica cerradura = new CerraduraElectronica();
       
        System.out.println("CONFIGURACIÓN DE CLAVE");
        while (true) {
            System.out.print("Configure una clave de 4 dígitos: ");
            String claveStr = sc.nextLine().trim();
            if (claveStr.matches("\\d{4}")) {
                cerradura.configurarClave(Integer.parseInt(claveStr));
                System.out.println("Clave configurada correctamente.\n");
                break;
            } else {
                System.out.println("Error: No cumple con las especificaciones sugeridas.\n");
            }
        }
        
        System.out.println("ACCESO");
        while (true) {
            if (cerradura.isBloqueada()) {
                System.out.println("\n BLOQUEADA)");
                System.out.print("¿Desea restaurar la cerradura? (S/N): ");
                String respuesta = sc.nextLine().trim().toUpperCase();
                
                if (respuesta.equals("S")) {
                    cerradura.restaurarCerradura();
                    System.out.println("Cerradura restaurada.\n");
                } else {
                    System.out.println("FIN.");
                    break;
                }
                continue;
            }
            System.out.print("Ingrese su clave: ");
            String intento = sc.nextLine().trim();
            if (!intento.matches("\\d{4}")) {
                System.out.println("Error: la clave debe tener exactamente 4 dígitos.\n");
                continue;
            }
            Integer claveIngresada = Integer.parseInt(intento);
            if (cerradura.validarClave(claveIngresada)) {
                System.out.println("\n BIENBENIDO");
                break;
            } else {
                System.out.println("Clave incorrecta. Intentos fallidos: " 
                        + cerradura.getIntentosFallidos() + "/3\n");
            }
        }
        
        sc.close();
    }
}