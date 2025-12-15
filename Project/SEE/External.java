package SEE;

import CIE.Internals;

public class External extends Internals {
    public int[] seeMarks = new int[5];

    public External(String usn, String name, int sem,
                    int[] internalMarks, int[] seeMarks) {
        super(usn, name, sem, internalMarks);
        this.seeMarks = seeMarks;
    }
}
