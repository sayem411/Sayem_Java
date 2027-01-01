public class minArray {
    public static void main(String[] args) {
        int[] array={12,45,7,89,23};
        int n = array.length;
        int min=array[0];
        for(int i=0;i<n;i++){
            if(array[i]<min){
                min=array[i];
            }
        }
        System.out.println("Minimum array is: "+min);

    }
}
