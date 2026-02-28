package practica;

import java.util.Scanner;

public class PracticaModularizacion {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {  //aqui abarca el proceso principal 
            System.out.println("**** MENU PRINCIPAL ****");
            System.out.println("1. Calculadora básica");
            System.out.println("2. Validación de contraseña");
            System.out.println("3. Números primos");
            System.out.println("4. Suma de números pares");
            System.out.println("5. Conversión de temperatura");
            System.out.println("6. Contador de vocales");
            System.out.println("7. Cálculo de factorial");
            System.out.println("8. Juego de adivinanza");
            System.out.println("9. Paso por referencia");
            System.out.println("10. Tabla de multiplicar");
            System.out.println("11. Salir");

            opcion = leerEntero(scanner, "Elige una opción: "); //aqui va la validacion con trycatch 
            System.out.println();

            switch (opcion) {
                case 1:
                    calculadoraBasica(scanner);
                    break;
                case 2:
                    validarContrasena(scanner);
                    break;
                case 3:
                    ejercicioNumerosPrimos(scanner);
                    break;
                case 4:
                    sumaNumerosPares(scanner);
                    break;
                case 5:
                    conversionTemperatura(scanner);
                    break;
                case 6:
                    contadorDeVocales(scanner);
                    break;
                case 7:
                    ejercicioFactorial(scanner);
                    break;
                case 8:
                    juegoAdivinanza(scanner);
                    break;
                case 9:
                    intercambioNumeros(scanner);
                    break;
                case 10:
                    tablaMultiplicar(scanner);
                    break;
                case 11:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
                    break;
            }

            System.out.println();

        } while (opcion != 11); //cuando se elige el 11 dentro del menú el programa termina

        scanner.close();
    }

    public static int leerEntero(Scanner scanner, String mensaje) { //metodo de validacion para que unicamente haya numeros enteros
        int numero;

        while (true) {
            System.out.print(mensaje);
            try {
                numero = scanner.nextInt();
                scanner.nextLine(); 
                return numero;
            } catch (Exception e) {
                System.out.println("Error: debes ingresar un número entero.");
                scanner.nextLine(); 
            }
        }
    }
    
    public static double leerDouble(Scanner scanner, String mensaje) { //aqui validacion para numeros decimales que ingrese el usuario
        double numero;

        while (true) {
            System.out.print(mensaje);
            try {
                numero = scanner.nextDouble();
                scanner.nextLine(); 
                return numero;
            } catch (Exception e) {
                System.out.println("Error: Ingresa unicamente números");
                scanner.nextLine(); 
            }
        }
    }
    
    public static double sumar(double a, double b) { //calculadora basica 
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;  
    }
    
    public static void calculadoraBasica(Scanner scanner) {
        System.out.println("*** CALCULADORA BÁSICA ***");

        double num1 = leerDouble(scanner, "Ingresa el primer número: ");
        double num2 = leerDouble(scanner, "Ingresa el segundo número: ");

        System.out.println("Elige la operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");

        int opcionOperacion = leerEntero(scanner, "Opción: ");

        double resultado;

        switch (opcionOperacion) {
            case 1:
                resultado = sumar(num1, num2);
                System.out.println("Resultado de la suma: " + resultado);
                break;
            case 2:
                resultado = restar(num1, num2);
                System.out.println("Resultado de la resta: " + resultado);
                break;
            case 3:
                resultado = multiplicar(num1, num2);
                System.out.println("Resultado de la multiplicación: " + resultado);
                break;
            case 4:
                if (num2 == 0) {
                    System.out.println("Error: no se puede dividir entre cero.");
                } else {
                    resultado = dividir(num1, num2);
                    System.out.println("Resultado de la división: " + resultado);
                }
                break;
            default:
                System.out.println("Opción de operación inválida.");
                break;
        }

        System.out.println(); 
    }
    
    public static void validarContrasena(Scanner scanner) { //ejercicio para validar la contraseña 
        System.out.println("*** Validar Contraseña ***");
    	String contrasena;

        do { //aqui este ciclo sirve para que la contraseña si o si sea 1234
            System.out.print("Ingresa la contraseña: ");
            contrasena = scanner.nextLine();

            if (!contrasena.equals("1234")) {
                System.out.println("Contraseña incorrecta. Intenta de nuevo.\n");
            }

        } while (!contrasena.equals("1234"));

        System.out.println("Acceso concedido.\n");
    }
    
    public static void ejercicioNumerosPrimos(Scanner scanner) { //ejercicio de numeros primos
        System.out.println("*** NÚMEROS PRIMOS ***");

        int numero = leerEntero(scanner, "Ingresa un número entero: ");

        if (esPrimo(numero)) {
            System.out.println(numero + " es un número primo.\n");
        } else {
            System.out.println(numero + " NO es un número primo.\n");
        }
    }
   
    public static boolean esPrimo(int n) {
        if (n <= 1) { //0 y 1 no son primos
            return false; 
        }

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) { //si tiene divisor no son primos
                return false; 
            }
        }

        return true; 
    }
    
    public static void sumaNumerosPares(Scanner scanner) { //aqui inicia el ejercicio de suma de pares 
        System.out.println("*** SUMA DE NÚMEROS PARES ***");

        int numero = leerEntero(scanner, "Ingresa un número entero (0 para terminar): ");
        int suma = 0;

        while (numero != 0) { // el ciclo termina cuando el usario ingresa el 0 

            if (numero % 2 == 0) {  // si es para se suma 
                suma += numero;
            }
            
            numero = leerEntero(scanner, "Ingresa otro número (0 para terminar): ");
        }

        System.out.println("La suma de los números pares ingresados es: " + suma + "\n");
    }
    
    public static double celsiusAFahrenheit(double c) { //conversion de temperatura 
        return (c * 9/5) + 32; //formula normal 
    }

    public static double fahrenheitACelsius(double f) {
        return (f - 32) * 5/9;
    }
    
    public static void conversionTemperatura(Scanner scanner) {
        System.out.println("*** CONVERSIÓN DE TEMPERATURA ***");
        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");

        int opcion = leerEntero(scanner, "Elige una opción: ");

        double valor = leerDouble(scanner, "Ingresa la temperatura: ");

        double resultado;

        switch (opcion) {
            case 1:
                resultado = celsiusAFahrenheit(valor);
                System.out.println("Resultado: " + resultado + " °F\n");
                break;

            case 2:
                resultado = fahrenheitACelsius(valor);
                System.out.println("Resultado: " + resultado + " °C\n");
                break;

            default:
                System.out.println("Opción inválida.\n");
                break;
        }
    }
    
    public static void contadorDeVocales(Scanner scanner) { //el contador de vocales de una oracion o frase 
        System.out.println("*** CONTADOR DE VOCALES ***");
        
        System.out.print("Ingresa una cadena de texto: ");
        String texto = scanner.nextLine();

        int cantidad = contarVocalesEnCadena(texto);

        System.out.println("La cadena tiene " + cantidad + " vocal(es).\n");
    }
    
    public static int contarVocalesEnCadena(String texto) {
        int contador = 0;
        String minusculas = texto.toLowerCase(); // se convierte toda la cadena para evitar mayusculas 

        for (int i = 0; i < minusculas.length(); i++) {
            char c = minusculas.charAt(i);

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }

        return contador;
    }
    
    public static void ejercicioFactorial(Scanner scanner) { //ejercicio de factorial 
        System.out.println("*** CÁLCULO DE FACTORIAL ***");

        int numero = leerEntero(scanner, "Ingresa un número entero (no negativo): ");

        if (numero < 0) {
            System.out.println("Error: el número no puede ser negativo.\n");
            return;
        }

        long resultado = calcularFactorial(numero);

        System.out.println("El factorial de " + numero + " es: " + resultado + "\n");
    }
    
    public static long calcularFactorial(int n) {
        long factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        return factorial;
    }
    
    public static void juegoAdivinanza(Scanner scanner) { //juego de adivinanza 
        System.out.println("*** JUEGO DE ADIVINANZA ***");
        System.out.println("Estoy pensando en un número del 1 al 100...");

        int secreto = (int) (Math.random() * 100) + 1;  
        int intento;

        do {
            intento = leerEntero(scanner, "Ingresa tu intento: ");

            if (intento < secreto) {
                System.out.println("El número secreto es MAYOR.\n");
            } else if (intento > secreto) {
                System.out.println("El número secreto es MENOR.\n");
            }

        } while (intento != secreto); //se repite hasta que se adivine 

        System.out.println("¡Correcto! ¡Adivinaste el número!\n");
    }

    public static void intercambioNumeros(Scanner scanner) { //paso por referencia 
        System.out.println("*** PASO POR REFERENCIA ***");

        int a = leerEntero(scanner, "Ingresa el primer número: ");
        int b = leerEntero(scanner, "Ingresa el segundo número: ");

        Numero num1 = new Numero(a);
        Numero num2 = new Numero(b);

        System.out.println("Antes del intercambio:");
        System.out.println("num1 = " + num1.valor);
        System.out.println("num2 = " + num2.valor);

        intercambiar(num1, num2);

        System.out.println("Después del intercambio:");
        System.out.println("num1 = " + num1.valor);
        System.out.println("num2 = " + num2.valor + "\n");
    }

    public static void intercambiar(Numero x, Numero y) {
        int temp = x.valor;
        x.valor = y.valor;
        y.valor = temp;
    }
    
    static class Numero {
        public int valor;

        public Numero(int valor) {
            this.valor = valor;
        }
    }
    
    public static void tablaMultiplicar(Scanner scanner) { //tabla de multuplica
        System.out.println("*** TABLA DE MULTIPLICAR ***");

        int numero = leerEntero(scanner, "Ingresa un número entero: ");

        System.out.println("Tabla del " + numero + ":");

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        System.out.println();
    }
}