import java.util.Arrays;

public class TwoSum{
public static void main(String[]args){

int [] numbers = {2,7,11,15};
int target = 29876542;

int[] twoSum = new int[2];

//output: [0,1];
//output because number[0] + number[1] ==9;
//we return[0,1]
//number[0]=2;
//and number[1] = 7;
//number[0]+number[1] = 2+7;

    for(int i = 0; i < numbers.length; i++){
         for(int j = i + 1; j < numbers.length; j++){
                 if(numbers[i] + numbers[j] ==target){
                 twoSum[0] = i;
                 twoSum[1] = j;
                }else{
                    System.out.print("its not summing the array");
                }
         }
    }

System.out.print(Arrays.toString(twoSum));
}
}
