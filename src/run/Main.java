package run;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import entidades.*;

public class Main {

    public static void main(String[] args) {

        Map<Integer, Usuario> usuarios = new HashMap<>();
        Integer tipo;
        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione el tipo de usuario que desea agregar");
        System.out.println("1) Administrador");
        System.out.println("2) Editor");
        System.out.println("3) Lector");

        while(true){

            tipo = sc.nextInt();
            sc.nextLine();

            if(tipo <= 0 || tipo >= 4){

                System.out.println("Ingresó una id equivocada");
            }
            else{

                break;
            }
        }

        // Aquí agrega los usuarios
        switch (tipo) {

            case 1:

                System.out.println("Ingrese el nombre del administrador");
                String nombreA = sc.nextLine();

                System.out.println("Ingrese el email del administrador");
                String emailA = sc.nextLine();

                Administrador admin = new Administrador(tipo, nombreA, emailA);
                usuarios.put(tipo, admin);
                break;
            case 2:

                System.out.println("Ingrese el nombre del editor");
                String nombreE = sc.nextLine();

                System.out.println("Ingrese el email del editor");
                String emailE = sc.nextLine();

                Editor editor = new Editor(tipo, nombreE, emailE);
                usuarios.put(tipo, editor);
                break;
            case 3:

                System.out.println("Ingrese el nombre del lector");
                String nombreL = sc.nextLine();

                System.out.println("Ingrese el email del lector");
                String emailL = sc.nextLine();

                Lector lector = new Lector(tipo, nombreL, emailL);
                usuarios.put(tipo, lector);
                break;
        }

        for(Map.Entry<Integer, Usuario> usuario : usuarios.entrySet()){

            Integer id = usuario.getKey();
            System.out.println("Usuario " + id);
        }
    }
}
