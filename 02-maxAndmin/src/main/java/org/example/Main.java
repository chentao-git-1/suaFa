package org.example;


public class Main {
    public static void main(String[] args) {


        int[] nums = {8, 3, 10, 2, 15, 6};
        int max=nums[0];
        int min=nums[0];
        for(int num:nums){
            if(max<num){
                max=num;
            }
            if(min>num){
                min=num;
            }

        }
        System.out.println("最大:"+max+"最小"+min);

    }
}