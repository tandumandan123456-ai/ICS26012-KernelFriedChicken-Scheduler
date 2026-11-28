public class FcfsDiskScheduler implements DiskScheduler {

    @Override
    public String getName() {
        return "FCFS";
    }

    @Override
    public DiskResult schedule(int[] arr, int head, int diskSize, boolean movingUp) {
        DiskResult result = new DiskResult(head);

        int size = arr.length;
        int count = 0;
        int distance, cur_track;
        int trueHead = head;

        for (int i = 0; i < size; i++) {
            cur_track = arr[i];

            distance = Math.abs(cur_track - head);
            count += distance;
            head = cur_track;

            result.moveTo(cur_track, true);
        }

        System.out.println("\nTOTAL HEAD MOVEMENT = " + count);
        System.out.println("Ave. Seek Time = " + (Double.valueOf(count) / Double.valueOf(arr.length)));
        System.out.print("Seek Sequence: " + trueHead);
        for (int i = 0; i < size; i++) {
            System.out.print(" -> " + arr[i]);
        }
        System.out.println(" -> END");

        return result;
    }
}
