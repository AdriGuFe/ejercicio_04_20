public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Por favor, introduzca un número entero (de 5 cifras como máximo): ");
        int numero = Integer.parseInt(System.console().readLine());
        boolean capicua = false;
        if (numero <10)
            capicua=true;
        if (!capicua && numero<1000){
            int primer = numero / ((numero<100)?10:100);
            int ultimo = numero% ((numero<100)?10:100);
            if (primer == ultimo)
                capicua=true;
        }
        if (!capicua && numero<10000){
            int primer = numero / 1000;
            int segundo = (numero % 1000)/100;
            int cuarto =numero %10;
            int tercero = (numero /10)%10;
            if (primer == cuarto && segundo== tercero)
                capicua=true;
        }
        if (!capicua && numero<100000){
            int primer = numero / 10000;
            int segundo = (numero % 10000) / 1000;
            int cuarto = (numero / 10) % 10;
            int quinto = numero%10; 
            if (primer == quinto && segundo == cuarto)
                capicua=true;
        }
        if (capicua)
            System.out.println("El número introducido  es capicúa");
        else
            System.out.println("El número introducido no es capicúa");
            
    }
}
