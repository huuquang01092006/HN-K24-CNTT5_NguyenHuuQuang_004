import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class b1 {
    public static void main(String[] args) {
        List<Double> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so luong sinh vien: ");
        int n = scanner.nextInt();
        if (n <= 0){
            System.out.println("Loi: So luong sinh vien khong hop le");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap diem: ");
            double diem = scanner.nextDouble();
            if(diem < 0 || diem > 10){
                System.out.println("Diem khong hop le");
            }else{
                list.add(diem);
            }
        }
        double min = list.get(0), max = list.get(0);
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i) < min){
                min = list.get(i);
            }else if(list.get(i) > max){
                max = list.get(i);
            }
        }
        System.out.print("Min: " + min + ", ");
        System.out.println("Max: " + max);

        double sum =0, average =0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        average = sum / list.size();
        System.out.println("Average: " + average);

        HashSet<Double> set = new HashSet<>(list);
        System.out.println("Unique (Asc): " + set.stream().sorted().toList());


        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i) >= 8.0){
                count++;
            }
        }
        System.out.println("Excellence: " + count);
    }
}