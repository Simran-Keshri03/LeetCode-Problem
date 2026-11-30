class Solution {
    public boolean isHappy(int n) {
        ArrayList <Integer> list = new ArrayList<>();
        while(true){
            int sum = 0;
            while(n>0){
                sum += Math.pow(n%10,2);
                n = n/10;
            }
            if(sum==1){
                return true;
            }if(list.contains (sum)){
                return false;
            }
            list.add(sum);
            n = sum;
            System.out.println(n);
        }
    }
}