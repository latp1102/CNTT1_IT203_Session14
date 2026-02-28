import java.util.*;

public class b2 {
   public static void main(String[] args) {
       Map<String, String> drug = new HashMap<>();
       drug.put("T01", "Paracetamol");
       drug.put("T02", "Ibuprofen");

       Scanner sc = new Scanner(System.in);
       System.out.println("Nhập mã thuốc: ");
       String code = sc.nextLine().trim();
       if(drug.containsKey(code)){
           System.out.println("Tên thuốc: " + drug);
       }else {
           System.out.println("Thuốc không có thuốc");
       }
   }
}
