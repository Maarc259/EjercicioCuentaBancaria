import java.util.Scanner;

public class libretonBasicoBBVA {

    //atributos
    private String titular;
    private double saldo;

    Scanner sc = new Scanner(System.in);




    public libretonBasicoBBVA (String nombreTitular){ //constructor donde solo pide el nombre del titular
        this.titular = nombreTitular;                   //e inicia una cuenta con ceros
        this.saldo = 0.0;



    }

//metodos
    //metodo para depositar
    public void depositar (){
        double cantidad;
        System.out.println("ingrese la cantidad a depositar");
        cantidad =  sc.nextDouble();

        if (cantidad > 0){
            this.saldo += cantidad;
            System.out.println("se ha depositado la cantidad de " + cantidad + " exitosamente");
        } else if (cantidad > 99000) {
            System.out.println("Error: se ha excedido el limite a depositar en el cajero. \n Acuda a ventanilla");

        } else {
            System.out.println("Error: la cantidad debe ser mayor a 0");
        }
    }

    //metodo para retirar
    public void retirar (){
        double cantidad;
        System.out.println("ingrese la cantidad a retirar");
        cantidad =  sc.nextDouble();

        if (cantidad > 0) { //un if para que la cantidad a retirar sea mayor que el saldo
            if (cantidad <= this.saldo) { //otro if para que la cantidad a retirar sea menor que el saldo o igual
                this.saldo -= cantidad;
                System.out.println("su retiro de " + cantidad + "fue existoso");

            } else {
                System.out.println("saldo insuficiente");
            }
        } else {
            System.out.println("error: la cantidad debe ser mayor que 0");
        }
    }
//metodo para cnsultar datos
    public void consultarSaldo(){//publicidad para que afine
        System.out.println("****************************");

        System.out.println("********Cajero BVVA*********");

        System.out.println("-----  sus datos son  -----");

        System.out.println("PUEDE OBTENER SU BBVA AZUL SIN COMMISION POR APERTURA");

        System.out.println("Titular de la cuenta" + this.titular);


        this.saldo = this.saldo - 25;
        System.out.println("su saldo actual es de" + this.saldo);

        System.out.println("EL USO DE ESTE SERVICIO TIENE UN COBRO DE $25 PESOS MXN");

        System.out.println("gracias por su preferencia:)");


    }




}
