package p000X;

/* loaded from: classes6.dex */
public final class BVI extends C0JW implements E6T {
    public final long A00;
    public final String A01;

    public BVI(long j, String str) {
        this.A00 = j;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVI) {
                BVI bvi = (BVI) obj;
                if (this.A00 != bvi.A00 || !C24750yX.areEqual(this.A01, bvi.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC22358AkJ.A03(this.A00));
    }
}
