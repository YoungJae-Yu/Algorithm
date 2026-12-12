class Solution extends SolBase {
    public int rand10() {
        while (true) {
            int a = (rand7() - 1) * 7 + rand7();
            if (a <= 40) {
                return (a - 1) % 10 + 1;
            }
            int b = (a - 41) * 7 + rand7();
            if (b <= 60) {
                return (b - 1) % 10 + 1;
            }
            int c = (b - 61) * 7 + rand7();
            if (c <= 20) {
                return (c - 1) % 10 + 1;
            }
        }
    }
}