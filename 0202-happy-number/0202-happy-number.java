import java.util.*;

class Solution {
    public boolean isHappy(int n) {

        HashSet<Integer> set = new HashSet<>();

        while(n != 1 && !set.contains(n)) {

            set.add(n);

            int sum = 0;

            while(n > 0) {
                int k = n % 10;
                sum += k * k;
                n = n / 10;
            }

            n = sum;
        }

        return n == 1;
    }
}