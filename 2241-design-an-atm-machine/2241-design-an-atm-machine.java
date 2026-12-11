class ATM {
    private long[] count;
    private final int[] denominations = {20, 50, 100, 200, 500};

    public ATM() {
        count = new long[5];
    }

    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < 5; i++) {
            count[i] += banknotesCount[i];
        }
    }

    public int[] withdraw(int amount) {
        int[] result = new int[5];
        long remaining = amount;

        // Greedily pick largest bills first
        for (int i = 4; i >= 0; i--) {
            long take = Math.min(count[i], remaining / denominations[i]);
            result[i] = (int) take;
            remaining -= take * denominations[i];
        }

        // If exact amount cannot be formed, cancel transaction
        if (remaining > 0) {
            return new int[]{-1};
        }

        // Deduct withdrawn notes from ATM inventory
        for (int i = 0; i < 5; i++) {
            count[i] -= result[i];
        }

        return result;
    }
}
