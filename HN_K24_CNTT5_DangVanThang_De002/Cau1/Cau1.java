package HN_K24_CNTT5_DangVanThang_De002.Cau1;

import java.util.*;

public class Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so luong sinh vien can trao hoc bong:");
        int n = sc.nextInt();
        sc.nextLine();
        if(n <= 0){
            System.out.println("So luong ko hop le");
            return;
        }
        // trường cần trao học bổng cho các học sinh đạt điểm tuyệt đối(mỗi ng chỉ nhận được 1 lần)
        // lọc ra danh sách mã học sinh nhận được học bổng(không trùng lặp)
        List<String> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            System.out.println("Nhap sinh vien:");
            list.add(sc.nextLine());
        }
        // sắp xếp các mã học sinh theo thứ tự tăng dần
        Set<String> set = new TreeSet<>(list);

        System.out.println("Danh sach da sap xep:");
        for (String s : set) {
            System.out.println(s);
        }

        //đếm số lượng học bổng cần trao
        System.out.println("So luong hoc bong can trao: " + set.size());
    }
}