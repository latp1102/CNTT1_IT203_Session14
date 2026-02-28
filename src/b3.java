import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class b3 {
    public static void main(String[] args) {
        Set<String> drug = new HashSet<>();
        drug.add("Aspirin");
        drug.add("Caffeine");
        drug.add("Paracetamol");
        Set<String> allergie = new HashSet<>();
        allergie.add("Penicillin");
        allergie.add("Aspirin");

        Set<String> warning = new HashSet<>(drug);
        warning.retainAll(allergie);
        Set<String> safe = new HashSet<>(drug);
        safe.removeAll(allergie);
        System.out.println("Thuốc: " + drug);
        System.out.println("Dị ứng: " + allergie);
        System.out.println("Cảnh báo: " + warning);
        System.out.println("Thành phần an toàn: " + safe);
    }
}
