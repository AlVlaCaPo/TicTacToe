package tictactoe;

import java.util.Scanner;

class Game{

    static Scanner scanner;

    public static void start(){
        char[][] board = new char[3][3];
        scanner = new Scanner(System.in);
        //Generamos el tablero limpio
        setBoard(board);
        //Pintamos el tablero
        printBoard(board);
        //Iniciamos los turnos
        int numberTurns = 0;
        while(true){
            String movement = scanner.nextLine();
            if(isValidMovement(movement, board, numberTurns)){
                printBoard(board);
                numberTurns++;
                if(numberTurns >= 5 && numberTurns < 9){
                    String status = checkGame(board);
                    if(status.contains("wins")){
                        System.out.println(status);
                        break;
                    }
                }else if(numberTurns == 9){
                    System.out.println(checkGame(board));
                    break;
                }
            }
        }
    }

    public static void setBoard(char[][]board){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public static void printBoard(char[][] board){
        printDelimiter();
        for (char[] fila : board) {
            System.out.print("| ");
            for (char columna : fila) {
                System.out.print(columna + " ");
            }
            System.out.print("|");
            System.out.println();
        }
        printDelimiter();
    }

    public static void printDelimiter(){
        System.out.println("---------");
    }

    public static boolean isValidMovement(String movement, char[][] board, int numberTurns){
        //Si no matchea debemos verificar porque
        String[]inputParts = movement.split("\\s");
        //Validamos que sean numero
        for(String part : inputParts){
            if(!isValidNumber(part)){
                System.out.println("You should enter numbers!");
                return false;
            }
        }
        //Validamos que sean dentro del rango
        int x = Integer.parseInt(inputParts[0]);
        int y = Integer.parseInt(inputParts[1]);
        if(x < 1 || x > 3 || y < 1 || y > 3){
            System.out.println("Coordinates should be from 1 to 3!");
            return false;
        }
        //Validamos que no hayan ocupado esa casilla
        if(board[x-1][y-1] != '_' && board[x-1][y-1] != ' '){
            System.out.println("This cell is occupied! Choose another one!");
            return false;
        }
        //Colocar el caracter que es indicado
        if(numberTurns % 2 == 0){
            board[x-1][y-1] = 'X';
        }else{
            board[x-1][y-1] = 'O';
        }
        return true;
    }

    public static boolean isValidNumber(String input){
        return input.matches("-?\\d+");
    }

    public static String checkGame(char[][] board){
        int totalX = 0;
        int totalO = 0;
        int totalEmpty = 0;
        int hasWinner = 0;
        String status = "";
        boolean foundCombination = false;
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){

                char currentChar = board[i][j];
                if(currentChar == 'X'){
                    totalX++;
                }else if(currentChar == 'O'){
                    totalO++;
                }else if(currentChar == ' '){
                    totalEmpty++;
                }

                //Por rendimiento no checar nada cuando ya hay un juego imposible
                if(!status.equals("Impossible") && currentChar != ' '){

                    //Analizando el juego del gato con que analicemos 5 casillas es suficiente
                    foundCombination = false;

                    //La 0,0
                    if(i == 0 && j == 0){

                        //Validamos la fila
                        if((board[i][j] == board[i][j+1] && board[i][j] == board[i][j+2]) ){
                            hasWinner++;
                            foundCombination = true;
                        }

                        //Validamos la columna
                        if((board[i][j] == board[i+1][j] && board[i][j] == board[i+2][j]) ){
                            hasWinner++;
                            foundCombination = true;
                        }

                        //Validamos las diagonales
                        if((board[i][j] == board[i+1][j+1] && board[i][j] == board[i+2][j+2]) ){
                            hasWinner++;
                            foundCombination = true;
                        }

                    }

                    // La 0,1
                    if(i == 0 && j == 1){
                        //Solo debemos checar vertical
                        if(board[i][j] == board[i+1][j] && board[i+1][j] == board[i+2][j]){
                            hasWinner++;
                            foundCombination = true;
                        }
                    }

                    // La 0,2
                    if(i == 0 && j == 2){
                        //Checamos la diagonal
                        if((board[i][j] == board[i+1][j-1] && board[i][j] == board[i+2][j-2]) ){
                            hasWinner++;
                            foundCombination = true;
                        }
                        //Checamos la vertical
                        if(board[i][j] == board[i+1][j] && board[i+1][j] == board[i+2][j]){
                            hasWinner++;
                            foundCombination = true;
                        }
                    }

                    // La 1,0
                    if(i == 1 && j == 0){
                        //Checamos la fila
                        if(board[i][j] == board[i][j+1] && board[i][j+1] == board[i][j+2]){
                            hasWinner++;
                            foundCombination = true;
                        }
                    }

                    // La 2,0
                    if(i == 2 && j == 0){
                        //Checamos la fila
                        if(board[i][j] == board[i][j+1] && board[i][j+1] == board[i][j+2]){
                            hasWinner++;
                            foundCombination = true;
                        }
                    }


                    if(hasWinner == 1 && foundCombination){
                        status = String.format("%c wins", currentChar);
                    }else if(hasWinner > 1){
                        status = "Impossible";
                    }

                }

            }
        }

        if(hasWinner == 0){
            if(totalEmpty > 0){
                status = "Game not finished";
            }else{
                status = "Draw";
            }
        }

        if(totalX > totalO + 1  || totalO > totalX + 1){
            status = "Impossible";
        }

        return status;

    }

}