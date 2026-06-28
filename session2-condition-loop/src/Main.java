import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    System.out.println();

    Scanner scan = new Scanner(System.in);
//    System.out.println("Tuoi cua ban: ");
//    int age = scan.nextInt();
//
//    System.out.println("Loai ve cua ban la: ");
//    String ticket = scan.nextLine();
//
//    if (age < 12) {
//      System.out.println("Free nha");
//    } else if ((age >= 60)) {
//      System.out.println("Gia ve la: 50000");
//    } else {
//      if (ticket.equalsIgnoreCase("VIP")) {
//        System.out.println("Gia ve la: 200000");
//      } else {
//        System.out.println("Gia ve la: 150000");
//      }
//    }


//   bai 5: tim so lon nhat trong 3 so
//    System.out.println("Nhap so 1:");
//    int n1 = scan.nextInt();
//
//    System.out.println("Nhap so 2:");
//    int n2 = scan.nextInt();
//
//    System.out.println("Nhap so 3:");
//    int n3 = scan.nextInt();
//
//    int max = 0;
//
//    if (n1 >= n2 && n1 >= n3) {
//      max = n1;
//    } else if (n2 >= n1 && n2 >= n3) {
//      max = n2;
//    } else {
//      max = n3;
//    }
//    System.out.println("so lon nhat la " + max);

//    2. vong lap
//      bai 1: in cac so tu 1 den 20
    int n = 5;
//    for (int i = 1; i <= n ; i++) {
//      System.out.println(i);
//    }
//    bai 2: in cac so chan tu 1 den 20
//    for (int i = 1; i <= n ; i++) {
//      if(i % 2 ==0) {
//        System.out.println(i);
//      }

//    bai 3: tinh tong cac so tu 1 -> n
//    int sum = 0;
//    for (int i = 1; i <= n ; i++) {
//      sum += i;
//    }
//    System.out.println("Tong cac so tu 1 toi " + n + " la: " + sum);
//    }
//    bai 4: in bang cuu chuong
    int number1 = 8;
    for (int i = 1; i <= 10; i++) {
      System.out.println(number1 + " x " + i + " = " + (number1 * i));
    }
  }
}