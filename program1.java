//odd or even using no return type and no parameter 

// No parameter ; No return type
import java.io.*;

class student {
    public void oddoreven() {
        int num = 20;

        if (num % 2 == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
    }
}

class program1 {
    public static void main(String[] args) {
        student s1 = new student();
        s1.oddoreven();
    }
}
