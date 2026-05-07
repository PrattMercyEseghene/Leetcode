public class Maximum{
public static void main(String[]args){
int [] numbers = {5,12,7,71,3};

System.out.println(maximum(numbers));

}

public static int maximum(int[]numbers){

int maximum = numbers[0];

for(int index =0; index<numbers.length;index++){

if(numbers[index]> maximum)

maximum = numbers[index];
}
return maximum;
}
}
