public class averageofarrayclasswork {
    public static void main(String[] args) {
         int[] arr1={2,3,4,5,65,6};
        int average=0;
        for(int i=0;i<arr1.length;i++){
            average+=arr1[i];
        }
        average/=arr1.length;
        System.out.println("the average of the arr element is "+average);
    }
}
