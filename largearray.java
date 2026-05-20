public class largearray{
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50,60,70,80,90,100};
        int max=arr[0];
        int min=arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Maximum element in the array is: " + max);
        System.out.println("Minimum element in the array is: " + min);
    }
}