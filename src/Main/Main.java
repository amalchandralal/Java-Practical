package Main;

import java.util.Arrays;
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
        String logs[][] = {
                {"Amal","core java","enrolled"},
                {"Amal","dbms","enrolled"},
                {"Ravi","data structures","enrolled"},
                {"Amal","os","completed"},
                {"Ravi","cn","enrolled"},
                {"Sneha","web development","completed"},
                {"Ravi","dbms","enrolled"},
                {"Sneha","java","enrolled"},
                {"Sneha","os","enrolled"}
        };
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<logs.length;i++){
            String user = logs[i][0];
            map.put(user,map.getOrDefault(user,0)+1);

        }
        List<Map.Entry<String,Integer>> List = new ArrayList<>(map.entrySet());
        Collections.sort(List,(a,b)-> b.getValue() -a.getValue());
        for(int i=0;i<3 && i<List.size();i++){
            System.out.println(List.get(i)+" ");
        }
    }

}
