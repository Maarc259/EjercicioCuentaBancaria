public class Main {
    public static void main(String[] args) {
        libretonBasicoBBVA miCUenta = new libretonBasicoBBVA("MArco Ramirez");


        System.out.println("//////");
        miCUenta.depositar(500);

        System.out.println("------");

        miCUenta.retirar(200);

        System.out.println("+++++++++++++");
        miCUenta.consultarSaldo();







        }
    }
