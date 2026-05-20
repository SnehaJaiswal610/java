//wap to find even multiple of 3 using array
public class mutilple {
       public static void main(String[] args) {
       
        int arr[] = {4, 1, 6, 9, 7,21,18}; /*creating and initializing*/
        /*for-each or enhanced for loop on array*/
        for(int n:arr){
            if(n%3==0 && n%2==0){
                System.out.println(arr[n]);
            }
        }
       
    }

}
