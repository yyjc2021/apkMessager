package p000X;

/* loaded from: classes6.dex */
public final class BR4 extends C0JW {
    public final int A00;
    public final long A01;
    public final String A02;

    public BR4(long j, int i, String str) {
        this.A01 = j;
        this.A00 = i;
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BR4) {
                BR4 br4 = (BR4) obj;
                if (this.A01 != br4.A01 || this.A00 != br4.A00 || !C24750yX.areEqual(this.A02, br4.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, ((((int) this.A01) * 31) + this.A00) * 31);
    }
}
