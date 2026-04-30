public class maxFrequency {
    public static int maxFreq(int[] arr){
        int candidate=-1;
        int vote=0;
        for(int num:arr){
            if(vote==0){
                candidate=num;
                vote=1;
            }
            else if(candidate==num){
                vote++;
            }
            else{
                vote--;
            }
        }
        return candidate;
    }
    public static void main(String[] args) {
        System.out.println(maxFreq(new int[] {1,2,2,3,4,4,5,6,7,8,7,4,3,3,3,3,3,3,3,3}));
        
    }
    
}
