class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        if(sum(gas) < sum(cost)) return -1;
        int index = -1;
        int curr_gas = 0;
        int[] diff = new int[gas.length];
        for(int i = 0; i < gas.length; i++) {
            curr_gas = curr_gas + gas[i] - cost[i];
            if(curr_gas < 0) {
                curr_gas = 0;
                index = -1;
            } else {
                if(index == -1) index = i;
            }
        }
        return index;
    }

    public int sum(int[] arr) {
        int sum = 0;
        for(int i : arr) sum += i;
        return sum;
    }

}
