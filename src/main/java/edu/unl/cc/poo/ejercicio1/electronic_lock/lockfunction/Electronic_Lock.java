package edu.unl.cc.poo.ejercicio1.electronic_lock.lockfunction;

public class Electronic_Lock {

    private Integer password;
    private int counter;
    private boolean locked;

    public void Lock() {
        password = null;
        counter = 0;
        locked = false;

    }

    public void setupPassword (Integer newPassword){
        if(newPassword == null) {
            System.out.println("Error: la contraseña es nula");
            return;
        }

        String pass = newPassword.toString();
        if(pass.length() != 4){
            System.out.println("Error: la contraseña debe tener 4 digitos");
            return;
        }

        this.password = newPassword;
        this.counter = 3;
        this.locked = false;
        System.out.println("la clave se a configurado con exito");
    }

    public boolean validate (Integer pass){
        if (locked){
            System.out.println("Ya no te quedan mas intentos");
            System.out.println("ACCESO BLOQUEADO");
            return false;
        }

        if (password == null){
            System.out.println("La clave aun no a sido confirgurada");
            return false;
        }

        if (pass == null){
            System.out.println("Por favor ingrese un numero");
            return false;
        }

        String pass2 = pass.toString();
        if (pass2.length() != 4){
            System.out.println("Ingrese un numero de 4 digitos por favor");
            return false;
        }

        if (password.equals(pass)){
            System.out.println("La clave es correcta");
            System.out.println("!ACCESO CONCEDIDO!");
            return true;
        } else {
            counter--;
            if (counter > 0){
                System.out.println("Clave Incorecta: Le queda "+counter+" intentos");
            } else {
                locked = true;
                System.out.println("ACCESO BLOQUEADO: no te quedan mas intentos");
            }
        }
        return false;
    }

    public boolean itsLocked(){
        return locked;
    }

    public void reset(){
        password = null;
        counter = 3;
        locked = false;
        System.out.println("Programa reiniciado");
    }

    public Integer getPassword() {
        return password;
    }

    public void setPassword(Integer password) {
        this.password = password;
    }

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }
}
