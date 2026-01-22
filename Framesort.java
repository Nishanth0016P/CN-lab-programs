import java.util.*;

class Lab2Sort {

    // Frame class
    static class Frame {
        int seqNo;          // sequence number (auto-generated)
        String data;        // data entered by user

        Frame(int seqNo, String data) {
            this.seqNo = seqNo;
            this.data = data;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();

        Frame[] frames = new Frame[n];

        // Taking only data input from user
        for (int i = 0; i < n; i++) {
            System.out.print("Enter data for frame " + (i + 1) + ": ");
            String data = sc.next();

            // Sequence number generated automatically
            frames[i] = new Frame(i + 1, data);
        }

        // Convert array to list and shuffle
        List<Frame> list = Arrays.asList(frames);
        Collections.shuffle(list);

        // Display frames before sorting
        System.out.println("\nBefore Sorting (Shuffled Frames):");
        for (Frame f : list) {
            System.out.println("Sequence No: " + f.seqNo + "  Data: " + f.data);
        }

        // Sort frames based on sequence number
        Collections.sort(list, Comparator.comparingInt(f -> f.seqNo));

        // Display frames after sorting
        System.out.println("\nAfter Sorting (Correct Order):");
        for (Frame f : list) {
            System.out.println("Sequence No: " + f.seqNo + "  Data: " + f.data);
        }

        sc.close();
    }
}
