package edu.unl.cc.poo.ejercicio1.electronic_lock.lockview;

import edu.unl.cc.poo.ejercicio1.electronic_lock.lockfunction.Electronic_Lock;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LockExecute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Electronic_Lock lock = new Electronic_Lock();
        System.out.println("BIENVENIDO");

        System.out.println("Elija una opcion del siguiente menu:");
        System.out.println("/////////////// MENU ///////////////");
        System.out.println("1. Configurar clave");
        System.out.println("2. Validar clave");
        System.out.println("3. Reiniciar sistema");
        System.out.println("0. Salir");
        int opcion = sc.nextInt();

        do {
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese una clave de 4 digitos");
                    Integer clave = sc.nextInt();
                    lock.setupPassword(clave);
                    break;
                case 2:
                    int contador = 3;
                    if (lock.itsLocked()) {
                        System.out.println("En este momento se encuentra bloquedo");
                        System.out.println("Es necesario reiniciar el programa");
                    } else {
                        System.out.println("Digite la clave por favor");
                        Integer password = sc.nextInt();
                        lock.validate(password);
                    }
                    break;
                case 3:
                    lock.reset();
                    break;
                default:
                    break;
            }
            System.out.println("Si desea salir presione 0, caso contrario presione un numero del menu");
            opcion = sc.nextInt();
        }while (opcion != 0);
        if (opcion == 0){
            System.out.println("GRASIAS POR USAR MI PROGRAMA");
            System.out.println("QUE TENGA UN BUEN DIA");
        }
        sc.close();
    }
}
