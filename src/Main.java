
import java.util.Arrays;
import java.util.Scanner;
import java.util.*;


public class Main {
    public  static  void main(String[] args){
//        Question find the unquie values;
        ArrayList<Integer> Numbers = new ArrayList<>(Arrays.asList(1,1,3,3,5,5,6,6,6,7,7,7));
//        solution 1
        ArrayList <Integer> newArrayList = new ArrayList<>();
        for(int i = 0; i < Numbers.size(); i++){
            if(!(newArrayList.contains(Numbers.get(i)))){
                newArrayList.add(Numbers.get(i));
            }
        }

        for (int i=0;i<newArrayList.size();i++){
            System.out.println(newArrayList.get(i));
        }
        //solution 2
//        int start = 0;
//        while(start < Numbers.size()){
//            if(Numbers.get(start).equals(Numbers.get(start+1))){
//                Numbers.remove(start+1);
//            }else{
//                start++;
//            }
//        }
        //list of words -> java microservice dev@ops Np089
        //return -> valid words
        //valid -> word character count <= 4
        //->    -> a-z , A-Z
        //-> output   ->java

//        String[] words ={ "java","microservice","dev@ops"};
//        for(String word : words){
//            if(word.length() <= 4){
//                boolean isValid = true;
//                for(int i=0;i < word.length();i++){
//                    char firstAlpha = word.charAt(i);
//                    if(!(((firstAlpha >= 'a') && (firstAlpha <= 'z')) || !(firstAlpha >= 'A' && firstAlpha <= 'Z'))){
//                        isValid = false;
//                        break;
//                    }
//                }
//                if (isValid) System.out.println(word);
//
//            }
//
//        }
//        HashMap<Integer,String> map = new HashMap<>();
//        map.put(1,"amal");
//        map.put(2,"akhil");
//        map.put(3,"jaish");
//        map.put(4,"aflah");
//        map.put(5,"firoz");
//        System.out.println(map.get(1));
//        for(Integer key : map.keySet()){
//            System.out.println("Key: "+ key + ",Values: " + map.get(key));
//        }
//        for (Map.Entry<Integer, String> entry : map.entrySet()) {
//            System.out.println(entry.getKey() + " = " + entry.getValue());
//        }
//        String logs[][] = {
//                        {"Amal","core java","enrolled"},
//                        {"Jaish","python fullstack","watching"},
//                        {"Ravi","data structures","enrolled"},
//                        {"Sneha","web development","completed"},
//                        {"Arjun","machine learning","enrolled"},
//                        {"Priya","java fullstack","watching"},
//                        {"Karthik","c programming","completed"},
//                        {"Meena","dbms","enrolled"},
//                        {"Rahul","operating systems","watching"},
//                        {"Anita","computer networks","completed"},
//                        {"Suresh","spring boot","enrolled"},
//                        {"Divya","react js","watching"},
//                        {"Vikram","angular","completed"},
//                        {"Neha","javascript","enrolled"},
//                        {"Amit","cloud computing","watching"},
//                        {"Pooja","devops","completed"},
//                        {"Rohan","cyber security","enrolled"},
//                        {"Kavya","ui ux design","watching"},
//                        {"Nikhil","blockchain","completed"},
//                        {"Swathi","artificial intelligence","enrolled"},
//                        {"Manoj","software testing","watching"},
//                        {"Ayesha","ethical hacking","completed"},
//                        {"Varun","linux administration","enrolled"},
//                        {"Isha","mysql","watching"},
//                        {"Deepak","mongodb","completed"},
//                        {"Sanjay","node js","enrolled"},
//                        {"Anjali","express js","watching"},
//                        {"Harish","flutter","completed"},
//                        {"Lakshmi","android development","enrolled"},
//                        {"Gokul","ios development","watching"},
//                        {"Bhavya","kotlin","completed"},
//                        {"Surya","swift","enrolled"},
//                        {"Nandini","data analytics","watching"},
//                        {"Akash","power bi","completed"},
//                        {"Ritu","tableau","enrolled"},
//                        {"Mohit","aws","watching"},
//                        {"Preeti","azure","completed"},
//                        {"Yash","google cloud","enrolled"},
//        };
    }

}
