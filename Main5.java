public class Main5 {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int search=5;
        int found=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==search){
                found=i;
                break;
            }

        }
        if(found!=-1){
            System.out.println("the elements are found:"+found);

        }
        else{
            System.out.println("element not found");
        }
    }
    
}
