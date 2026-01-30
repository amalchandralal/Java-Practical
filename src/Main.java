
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

    }

}
