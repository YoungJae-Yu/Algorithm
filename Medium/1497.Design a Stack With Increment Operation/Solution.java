class CustomStack {
    private final int[] st;
    private final int[] inc;
    private int size;

    public CustomStack(int maxSize) {
        st = new int[maxSize];
        inc = new int[maxSize];
    }

    public void push(int x) {
        if (size < st.length) {
            st[size] = x;
            inc[size] = 0;
            size++;
        }
    }

    public int pop() {
        if (size == 0) return -1;
        size--;
        int res = st[size] + inc[size];
        if (size > 0) inc[size - 1] += inc[size];
        inc[size] = 0;
        return res;
    }

    public void increment(int k, int val) {
        int i = Math.min(k, size) - 1;
        if (i >= 0) inc[i] += val;
    }
}