package app;

public class App {
    //NOTA: nuevo metodo main en JAVA 25
    void main(){
        IO.println("Hola mundo java 25");

        //Variables
        byte x1 = 127;
        short x2 = 32_167;
        int x3 = 2_147_483_647;
        char x = 'a';
        boolean y = true;

        //Wrapper class
        String xyz = "agustin";
        Integer age = 35;

        //Java promotions:
        // Hace operaciones aritmeticas entre los primitivos byte por regla me regresa un entero
        //short + int = int. short + short = int
        //int + float = (max type)
        //long + double = (max type)
        byte a = 5;
        byte b = 10;
        int c = a + b;
    }
}
