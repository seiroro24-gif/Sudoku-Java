    import java.util.ArrayList;
    import java.util.Collections;
    import java.util.Arrays;
    import java.util.List;
    import java.util.Scanner;

    public class Sudoku {
        static Scanner tecl = new Scanner(System.in);
        public static void main(String[] args) {
            int[][] tablero = new int[9][9];
            generarSudoku(tablero, 0, 0);
            int[][] tableroImprimir =  new int[9][9];
            duplicarTablero(tablero, tableroImprimir);
            String [] letras = {"a","b","c","d","e","f","g","h","i"};
            int minimo = 0;
            int maximo = 0;
            int vidas = 0;
            boolean mostrarInstrucciones = true;
                System.out.printf("Selecione una dificultad%n"
                + " 1-Facil%n"
                + " 2-Medio%n"
                + " 3-Dificil%n");
            int opcion = tecl.nextInt();
            tecl.nextLine();
            System.out.println("");
                if (opcion == 1){
                    minimo = 36;
                    maximo = 45;
                    vidas = 3;
                }else if (opcion == 2){
                    minimo = 30;
                    maximo = 35;
                    vidas = 4;
                }else if (opcion == 3){
                    minimo = 24;
                    maximo = 29;
                    vidas = 5;
                }else {
                    System.out.println("Opcion introducida no valida");
                }
            int numerosVisibles = numAleatorio(minimo, maximo);
            for (int i = 0; i < 81 - numerosVisibles; i++){
                borrarNumeros(tableroImprimir);
            } 
            do {
                if (mostrarInstrucciones){
                        System.out.printf("Introduzca en el siguiente orden las coordenadas y el numero que vaya alli:%n" +
                            "x = coordenadas de las columna ( las de arriba) %n" +
                            "y = coordenada de las filas ( las de la izquierda) %n" +
                            "numero = numero que desea cmprobar %n" +
                            "(x,y,numero)%n" +
                            "Ejemplo: a,f,1%n%n"
                        );
                        System.out.println("¿ Desea que se vuelvan a mostrar estas instrucciones ?");
                        String mostrar = tecl.nextLine();
                        if (mostrar.toLowerCase().equals("no")){
                            mostrarInstrucciones = false;
                        } else if (!mostrar.toLowerCase().equals("si")){
                            System.out.println("Palabra no reconocida, porfavor vuelva a intentar");
                            continue;
                        }
                        System.out.println("");
                        
                }
                imprimirSudoku(tableroImprimir,letras,vidas);
                System.out.println("Introduzca las coordenadas con su valor:");
                String coordenadasString = tecl.nextLine();
                String [] coordenadas = coordenadasString.split(",");
                if (coordenadas.length != 3){
                    System.out.printf("Has introducido mal las coordenadas, porfavor vuelva a intentarlo %n%n");
                    continue;
                }
                vidas = comprobarTableroImprimido(tablero,tableroImprimir, letras, coordenadas [0], coordenadas[1], Integer.parseInt(coordenadas[2]), vidas);
                
            }while (comprobarNumeroTablero(tableroImprimir) && vidas != 0);
            if ( vidas == 0){
                System.out.printf("Game Over. Perdiste todas tus vidas !!%n%n");
            }else{
            System.out.printf("Enhorabuena !!! , resolviste el sudoku exitosamente%n%n");
            }
            
            
        }

     public static void duplicarTablero (int [][] tablero, int [][] tableroImprimir){
        for (int y = 0; y < 9 ; y++){
            for (int x = 0; x < 9; x++){
                tableroImprimir [y][x] = tablero [y][x];
            }
        }
     }
     public static boolean comprobarNumeroTablero ( int [][] tableroImprimir){
        for (int y = 0; y < 9 ; y++){
            for (int x = 0; x < 9; x++){
                if (tableroImprimir [y][x] == 0){
                    return true;
                }
            }
        }
        return false;
     }
     public static int comprobarTableroImprimido (int [][] tablero, int[][] tableroImprimir, String [] letras, String EjeX, String EjeY,  int numero, int vidas ){
                int columnas = Arrays.asList(letras).indexOf(EjeY);
                int filas = Arrays.asList(letras).indexOf(EjeX);
                
                if (filas == -1 || columnas == -1){
                    System.out.println("Se ha introducido una letra no valida");
                    
                } else if (numero > 9 || numero < 1 ){
                    System.out.println("Se ha introducido un numero no valido");
                    
                } else if (tablero [columnas] [filas] == numero){
                    System.out.println("Numero correcto !!");
                    tableroImprimir [columnas] [filas] = numero;
                    
                }else {
                    vidas -= 1;
                    System.out.printf("%s%n",vidas == 0? "":"Numero incorrecto");
                }
                
                System.out.println(""); 
                return vidas;   
     }
     public static String cadenaVidas (int vidas){
        String corazones = "";
        for (int i = 1; i <= vidas; i++){
            corazones = corazones + "❤";
        }
        return corazones;
     }
     public static void imprimirSudoku(int[][] tableroImprimir,String [] letras, int vidas) {
        String corazones = cadenaVidas(vidas);
        System.out.printf("    a b c   d e f   g h i     vidas:%n");//♡♥
        System.out.printf("                              %s%n",corazones);
                for (int y = 0; y < 11; y++) {
                    for (int x = 0; x < 9; x++) {
                        int columnasLimpias = y < 3 ? y : (y < 7 ? y - 1 : y - 2);
                        if (x == 0 ){
                            System.out.printf ("%s",((y+1) % 4 == 0?"    --": letras[columnasLimpias] +"   " + 
                                detectarCerosTablero(tableroImprimir, columnasLimpias, x) + " "));
                        }
                        else if ((x == 2 || x == 5)  ) {
                            if (y != 3 && y != 7 ){
                                System.out.printf ("%s",detectarCerosTablero(tableroImprimir, columnasLimpias, x) + " ");
                            } else {
                                System.out.print ("--");
                            }
                            System.out.print ("| ");
                        } else if (y == 3 || y == 7 ) {
                            if (x != 0){
                                System.out.print("--");  
                            }
                        }else{
                            System.out.printf ("%s",detectarCerosTablero(tableroImprimir, columnasLimpias, x) + " ");
                        } 
                        }
                        System.out.println("");
                    }
                    System.out.println("");
                    
                }

        public static char detectarCerosTablero (int [][] tableroImprimir, int columna, int fila){
            if  ( tableroImprimir [columna][fila] == 0){
                return '·';
            }else{
                char numero = Character.forDigit(tableroImprimir [columna][fila], 10);
                return numero;
            }
        }
        // cambiar numeros visibles 
        public static void borrarNumeros (int [][] tableroImprimir){
            int num1 = numAleatorio(0,8);
            int num2 = numAleatorio(0,8);
            if (tableroImprimir [num1][num2] == 0){
                borrarNumeros (tableroImprimir);
            }else{
                tableroImprimir [num1][num2] = 0;
            }
            
        }
        public static int numAleatorio (int minimo, int maximo){
            return (int) (Math.random() * (maximo - minimo + 1)) + minimo;
        }

        // Comprueba si un número ya aparece en la fila indicada
        public static boolean filaRepetida(int[][] tablero, int fila, int numero) {
            for (int i = 0; i < 9; i++) {
                if (tablero[i][fila] == numero) {
                    return true; // Número repetido
                }
            }
            return false; // No hay repetidos
        }

        // Comprueba si un número ya aparece en la columna indicada
        public static boolean columnaRepetida(int[][] tablero, int columna, int numero) {
            for (int i = 0; i < 9; i++) {
                if (tablero[columna][i] == numero) {
                    return true;
                }
            }
            return false;
        }

        // Comprueba si un número ya aparece en el bloque 3x3 correspondiente
        public static boolean cuadradoRepetido(int[][] tablero, int inicioFilas, int inicioColumnas, int numero) {
            for (int y = inicioColumnas; y < inicioColumnas + 3; y++) {
                for (int x = inicioFilas; x < inicioFilas + 3; x++) {
                    if (tablero[y][x] == numero) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Genera el Sudoku mediante backtracking
        public static boolean generarSudoku(int[][] tablero, int filaIni, int columnaIni) {

            // Caso base: se han completado las nueve filas
            if (columnaIni == 9) {
                return true;
            }

            // Creamos una lista con los números del 1 al 9
            List<Integer> numeros = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));

            // Mezclamos los números para generar sudokus diferentes
            Collections.shuffle(numeros);

            // Probamos los números en orden aleatorio
            for (int num : numeros) {

                // Comprobamos si el número cumple las reglas
                if (comprobarSudoku(tablero, filaIni, columnaIni, num)) {

                    // Colocamos el número en el tablero
                    tablero[columnaIni][filaIni] = num;

                    // Avanzamos a la siguiente casilla
                    int fila = filaIni + 1;
                    int columna = columnaIni;
                    if (fila == 9) {
                        fila = 0;
                        columna = columnaIni + 1;
                    }

                    // Intentamos completar el resto del tablero
                    if (generarSudoku(tablero, fila, columna)) {
                        return true;
                    }

                    // Si falla, deshacemos la decisión
                    tablero[columnaIni][filaIni] = 0;
                }
            }

            // Ningún número ha permitido completar el tablero
            return false;
        }

        // Comprueba las tres reglas del Sudoku
        public static boolean comprobarSudoku(int[][] tablero, int fila, int columna, int numero) {

            if (filaRepetida(tablero, fila, numero)) {
                return false;
            } else if (columnaRepetida(tablero, columna, numero)) {
                return false;
            } else if (cuadradoRepetido(tablero, (fila / 3) * 3, (columna / 3) * 3, numero)) {
                return false;
            }

            return true; // El número cumple las tres reglas
        }
    }
