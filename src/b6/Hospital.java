package b6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Hospital {
    public static void main(String[] args) {
        List<Patient> patients = new ArrayList<>();
        patients.add(new Patient("Lan", 45, "Tim mạch"));
        patients.add(new Patient("Hùng", 50, "Nội tiết"));
        patients.add(new Patient("Mai", 38, "Tim mạch"));

        Map<String, List<Patient>> deparmentMap = new HashMap<>();
        for (Patient p : patients){
            String dept = p.getDepartment();
            if(!deparmentMap.containsKey(dept)){
                deparmentMap.put(dept, new ArrayList<>());
            }
            deparmentMap.get(dept).add(p);
        }
        for (String dept : deparmentMap.keySet()){
            System.out.println("Khoa" + dept + "-> " + deparmentMap.get(dept));
        }
        List<Patient> TimMach = deparmentMap.get("Tim mạch");
        if(TimMach != null){
            for (Patient p : patients){
                System.out.println(p);
            }
        }
        String maxDept = null;
        int maxSize = 0;
        for (Map.Entry<String, List<Patient>> entry : deparmentMap.entrySet()){
            if(entry.getValue().size() > maxSize){
                maxSize = entry.getValue().size();
                maxDept = entry.getKey();
            }
        }
        System.out.println("Khoa " + maxDept + " đang đông nhất (" + maxSize + " bệnh nhân)");
    }
}
