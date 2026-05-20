public class palindrome {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,1};
        int s=0;
        int e=arr.length-1;
        boolean isPalindrome=true;
        for(int i=0;i<arr.length;i++){
            if(arr[s]==arr[e]){
                s++;
                e--;
            } else {
                isPalindrome=false;
                break;
            }
        }
        if(isPalindrome){
            System.out.println("It is a palindrome");
        } else {
            System.err.println("Not a palindrome");
        }
        }

    }

