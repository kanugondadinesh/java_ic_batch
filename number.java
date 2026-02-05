public class number {
    public static int Max(int[]nums) {
        int max=nums[0];
        for (int i:nums){
            if (max<i){
                max=i;
            }
        }
        return max;
    }

    public static int min(int []nums) {
        int min=nums[0];
        for(int i :nums){
            if  (min>i){
                min=i;
            }
        }
        return min;
    }

    public static int sum(int[]nums) {
        int sum=0;
        for (int i :nums){
            sum=sum+i;
        }
        return sum;
    }
    public static void main(String[] args) {
        int []nums={50,20,60,35,8,95,55};
        System.out.println("max : "+Max(nums));
        System.out.println("min : "+min(nums));
        System.out.println("sum : "+sum(nums));
    }
}
