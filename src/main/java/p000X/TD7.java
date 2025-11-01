package p000X;

/* loaded from: classes11.dex */
public final class TD7 {
    public int A00;
    public int A01;
    public int A02;
    public Object[] A03;

    public TD7() {
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
        this.A00 = iNumberOfLeadingZeros - 1;
        this.A01 = (int) (0.75f * iNumberOfLeadingZeros);
        this.A03 = new Object[iNumberOfLeadingZeros];
    }
}
