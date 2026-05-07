public class Palindrome{
public static void main(String[]args){
//if x is a palindrome and false otherwise;
//let's use 151;

int x = 17698765;
int original = x;
int reversed = 0;

    while(x!=0){
        int digit = x % 10;
        reversed = reversed * 10 + digit;
        x /= 10;
        }
        if(original == reversed){
            System.out.print(true);
            
         } else{
            
            System.out.println(false);
            
        }


}

}

