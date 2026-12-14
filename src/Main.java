// 1
//import java.util.Scanner;
//
//void main() {
//    Scanner sc = new Scanner(System.in);
//
//    int n = sc.nextInt();
//    int sum = 0;
//
//    for (int i = 1; i <= n; i++) {
//        sum = sum + i;
//    }
//
//    double average = (double) sum / n;
//
//    System.out.println(average);
//}


// 2

//import java.util.Scanner;
//
//void main() {
//    Scanner sc = new Scanner(System.in);
//
//    int n = sc.nextInt();
//
//    int power = 1;
//
//    while (power * 2 <= n) {
//        power = power * 2;
//    }
//
//    while (power > 0) {
//        if (n >= power) {
//            System.out.print(power + " ");
//            n = n - power;
//        }
//
//        power = power / 2;
//    }
//}


// 3

//void main() {
//    for (int i = 1; i <= 15; i++) {
//
//        if (i % 2 == 0 || i == 5 || i == 7 || i == 11) {
//            continue;
//        }
//
//        System.out.println(i);
//    }
//}


// 4

//import java.util.Scanner;
//
//void main() {
//    Scanner sc = new Scanner(System.in);
//
//    String binary = sc.nextLine();
//
//    int decimal = 0;
//
//    for (int i = 0; i < binary.length(); i++) {
//        decimal = decimal * 2 + (binary.charAt(i) - '0');
//    }
//
//    System.out.println(decimal);
//}

// 5

//import java.util.Scanner;
//
//void main() {
//    Scanner sc = new Scanner(System.in);
//
//    int n = sc.nextInt();
//
//    String binary = "";
//
//    if (n == 0) {
//        binary = "0";
//    }
//
//    while (n > 0) {
//        int remainder = n % 2;
//        binary = remainder + binary;
//        n = n / 2;
//    }
//
//    System.out.println(binary);
//}


// 6

import java.util.Scanner;
import java.util.Random;

void main() {
    Scanner sc = new Scanner(System.in);
    Random random = new Random();

    int x = random.nextInt(100) + 1;

    int guess = 0;

    while (guess != x) {
        System.out.print("შეიყვანე რიცხვი 1-დან 100-მდე: ");
        guess = sc.nextInt();

        if (guess > x) {
            System.out.println("ჩაფიქრებულ რიცხვზე ნაკლებია");
        } else if (guess < x) {
            System.out.println("ჩაფიქრებულ რიცხვზე მეტია");
        } else {
            System.out.println("სწორია! გამოიცანი!");
        }
    }
}