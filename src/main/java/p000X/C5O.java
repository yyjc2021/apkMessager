package p000X;

/* loaded from: classes6.dex */
public final class C5O extends AbstractC26048CPr {
    public Integer A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5O) {
                C5O c5o = (C5O) obj;
                if (!C24750yX.areEqual(this.A01, c5o.A01) || this.A00 != c5o.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A01);
        int iIntValue = this.A00.intValue();
        return iA03 + AbstractC22353AkE.A04(1 != iIntValue ? "SUGGESTED" : "MORE", iIntValue);
    }
}
