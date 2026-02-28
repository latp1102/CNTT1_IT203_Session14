package demo;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class DS {
    public static void main(String[] args) {
        Set<String> emails = new  HashSet<String>();
        emails.add("nva@gmail.com");
        System.out.println("ds");
        for (String email : emails){
            System.out.println(email);
        }
        Iterator<String> iterator = emails.iterator();
    }
}
