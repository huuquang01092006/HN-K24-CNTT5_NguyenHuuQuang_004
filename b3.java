import java.util.*;

public class b3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap chuoi: ");
        String str = scanner.nextLine();
        int flag = -1;
        if (str == null || str.equals(" ")) {
            System.out.println("Loi: chuoi khong hop le");
            flag = -1;

        } else {
            flag = 0;
        }
        if (flag == -1) {
            System.out.println("Loi: chuoi khong hop le");
            return;
        }
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }
        String str2 = "";
        String str3 = "";
        str3 += stack.toString();
        while (!stack.isEmpty()) {
            str2 += stack.pop();
        }
        System.out.println(str3);
        System.out.println(str.toLowerCase());
        System.out.println(str2.toLowerCase());
        if(str.toLowerCase().equals(str2.toLowerCase())){
            System.out.println("Chuoi doi xung");
        }else {
            System.out.println("Chuoi khong doi xung");
        }
    }
}
