
import java.util.*;

public class prique {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] nums = {2,4,12,6,3,8,1,24};
        for(int i=0;i<nums.length;i++)
        {
            pq.add(nums[i]);
        }
        while(pq.size() > 1)
        {
            int top1=pq.poll();
            int top2=pq.poll();
            pq.add(top1+top2);
        }
        System.out.println(pq.peek());
    }
}
