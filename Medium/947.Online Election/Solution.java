class TopVotedCandidate {
    private final int[] times;
    private final int[] leaders;

    public TopVotedCandidate(int[] persons, int[] times) {
        this.times = times;
        int n = persons.length;
        leaders = new int[n];
        int[] count = new int[n + 1];
        int lead = -1;
        for (int i = 0; i < n; i++) {
            int p = persons[i];
            count[p]++;
            if (lead == -1 || count[p] >= count[lead]) {
                lead = p;
            }
            leaders[i] = lead;
        }
    }

    public int q(int t) {
        int lo = 0, hi = times.length - 1;
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if (times[mid] <= t) lo = mid;
            else hi = mid - 1;
        }
        return leaders[lo];
    }
}