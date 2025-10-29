package edu.unl.cc.j.practica.cerradura.electronica;

/**
 *
 * @author (CRISTIAN GUAMAN)
 */
public class CerraduraElectronica {

    private Integer clave;
    private int intentosFallidos;
    private boolean bloqueada;

    public CerraduraElectronica() {
        this.intentosFallidos = 0;
        this.bloqueada = false;
        this.clave = null;
    }

    public void configurarClave(Integer clave) {
        if (clave == null) {
            throw new IllegalArgumentException("La clave no puede ser nula");
        }
        if (clave >= 0001 && clave <= 9999) {
            this.clave = clave;
        } else {
            throw new IllegalArgumentException("La clave debe constar de 4 dígitos (1000-9999)");
        }
    }

    public boolean validarClave(Integer claveIgresada) {
        if (bloqueada) {
            return false;
        }
        if (clave == null) {
            return false;
        }
        if (claveIgresada.equals(clave)) {
            intentosFallidos = 0;
            return true;
        } else {
            intentosFallidos++;

            if (intentosFallidos >= 3) {
                bloqueada = true;
            }
            return false;
        }
    }

    public void restaurarCerradura() {
        this.intentosFallidos = 0;
        this.bloqueada = false;
    }

    //geters y seters
    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public boolean isBloqueada() {
        return bloqueada;
    }

    @Override
    public String toString() {
        return "CerraduraElectronica(" + "clave=" + clave + ","
                + " intentosFallidos=" + intentosFallidos + ", bloqueada="
                + bloqueada + ')';
    }
}

//public Integer getClave() {
//return clave;
//}
//public void setClave(Integer clave) {
//   this.clave = clave;
// }
//public void setIntentos_fallidos(int intentosFallidos) {
//this.intentosFallidos = intentosFallidos;
//}
//public void setBloquear(boolean bloquear) {
//this.bloqueada = bloquear;
//}

