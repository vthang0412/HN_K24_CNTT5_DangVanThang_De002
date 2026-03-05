package HN_K24_CNTT5_DangVanThang_De002.Cau2;

import java.util.*;

public class Cau2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        // Sử dụng map để lưu:
        // key :độ dài của từ(số nguyên)
        //value: danh sách có cùng độ dài đó (chỉ lưu 1 lần,ko chứa từ trùng lặp)
        // chuyển toàn bộ về chữ thươngf
        // bỏ qua dấu chấm và phẩy để xử lý
        Scanner input = new Scanner(System.in);
        String n = input.nextLine();

        n = n.toLowerCase();
        n = n.replace(".", "").replace(",", "");

        String[] words = n.split("\\s+");

        Map<Integer, Set<String>> chars = new TreeMap<>();

        for (String word : words) {
            int length = word.length();
            chars.putIfAbsent(length, new TreeSet<>());
            chars.get(length).add(word);
        }

        System.out.printf("%-10s | %s%n", "Do dai", "Danh sach tu");
        System.out.println("-----------|------------------");

        chars.forEach((length, set) ->
                System.out.printf("%-10d | %s%n", length, set)
        );
    }
}