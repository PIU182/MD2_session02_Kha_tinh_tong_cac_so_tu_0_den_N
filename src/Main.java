import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nhap vao so nguyen duong: ");
        int number = Integer.parseInt(input.nextLine());
        int sum = 0;
        if (number <= 0) {
            System.err.println("Số nhập vào không hợp lệ");
        }
        else {
            for(int i = 1; i <= number; i++) {
                sum += i;
            }
            System.out.printf("Tong cac so tu 1 den %d la: %d\n", number, sum);
        }
    }
}
