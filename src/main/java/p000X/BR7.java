package p000X;

/* loaded from: classes6.dex */
public final class BR7 extends C0JW {
    public int A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public BR7(String str, String str2, int i, boolean z) {
        this.A00 = i;
        this.A02 = str;
        this.A01 = str2;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BR7) {
                BR7 br7 = (BR7) obj;
                if (this.A00 != br7.A00 || !C24750yX.areEqual(this.A02, br7.A02) || !C24750yX.areEqual(this.A01, br7.A01) || this.A03 != br7.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, this.A00 * 31)), this.A03);
    }
}
