package p000X;

/* loaded from: classes10.dex */
public final class QJR {
    public int A00;
    public int A01;
    public int A02;
    public int[] A03;

    public QJR() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.A00 = iHighestOneBit - 1;
        this.A03 = new int[iHighestOneBit];
    }
}
