class Solution {
    public double averageWaitingTime(int[][] customers) {
        /*
            chefWaiting -> 0
            currentCustomerWait -> chef wait + order time
        */

        long totalWaitTime = 0; // 10k
        int chefFreeAt = 0; // 20k

        for (int[] customer : customers) {
            if (chefFreeAt == 0) {
                chefFreeAt = customer[0] + customer[1];
                totalWaitTime = customer[1];
                continue;
            }

            totalWaitTime = chefFreeAt > customer[0] ? (totalWaitTime + chefFreeAt - customer[0]) : totalWaitTime;
            totalWaitTime += customer[1];
            // chefFreeAt += customer[1];
            chefFreeAt = chefFreeAt < customer[0] ? (customer[0] + customer[1]) : chefFreeAt + customer[1]; 
            // System.out.println(totalWaitTime);
            // System.out.println(chefFreeAt);
        }

        return  (double) totalWaitTime / customers.length;
    }
}