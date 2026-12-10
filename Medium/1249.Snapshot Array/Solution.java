import java.util.*;

class SnapshotArray {

    private final TreeMap<Integer, Integer>[] maps;
    private int snapId = 0;

    @SuppressWarnings("unchecked")
    public SnapshotArray(int length) {
        maps = new TreeMap[length];
    }

    public void set(int index, int val) {
        if (maps[index] == null) {
            maps[index] = new TreeMap<>();
        }
        maps[index].put(snapId, val);
    }

    public int snap() {
        return snapId++;
    }

    public int get(int index, int snap_id) {
        if (maps[index] == null) return 0;
        Map.Entry<Integer, Integer> e = maps[index].floorEntry(snap_id);
        return e == null ? 0 : e.getValue();
    }
}