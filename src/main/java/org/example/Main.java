package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String purpura="\u001B[35m";

        System.out.println(purpura+"licorera donde juancho 🍾");

        System.out.println("1. coctel bloody mary -->38000🍺");

        System.out.println("2. coctel mimosa --> 25000🍷");

        System.out.println("3. coctel mojito --> 35000🍺");

        System.out.println("4. coctel de biche --> 24000🍸");

        System.out.println("5. coctel de flores --> 28000🍹");

        System.out.println("6. coctel cucaracho --> 30000🥂");

        System.out.println("7. coctel paisa --> 18000🍻");

        System.out.println("8. coctel refajo colombiano --> 20000🧋");

        System.out.println("bienvenido.... queremos conocerte");

        String nombreCliente;
        String nombreAcompañante;
        String telefonoCliente;
        Scanner leerteclado= new Scanner(System.in);

        System.out.println("cual es su nombre 🤔");
        nombreCliente=leerteclado.nextLine();
        System.out.println("como se llama su acompañante 👹");
        nombreAcompañante=leerteclado.nextLine();
        System.out.println("cual es tu telefono:☎️");
        telefonoCliente=leerteclado.nextLine();

        System.out.println("tus datos recojidos: ");
        System.out.println("su nombre es:"+nombreCliente);
        System.out.println("su acompañante es:"+nombreAcompañante);
        System.out.println("su telefono es:"+telefonoCliente);

        System.out.println("registrando tu orden");
        Integer opcionMenu=100;
        Integer cantidadpedidaCliente;
        Integer cantidadpedidaAcompañante;

        while (opcionMenu !=9){
            System.out.println("que coctel queres?");
            opcionMenu=leerteclado.nextInt();

            //evaluando el pedido
            if (opcionMenu==1){
                System.out.println("elejiste bloody mary❤️");
                System.out.println("cuantos cocteles lleva el pedido?");
                cantidadpedidaCliente=leerteclado.nextInt();
                System.out.println("el cliente pidio"+cantidadpedidaCliente);


            }else if (opcionMenu==2){
                System.out.println("elejiste mimosa❤🍸");
                System.out.println("cuantos cocteles lleva el pedido?");
                cantidadpedidaCliente=leerteclado.nextInt();
                System.out.println("el cliente pidio"+cantidadpedidaCliente);

            }else{


            }
        }


    }
}