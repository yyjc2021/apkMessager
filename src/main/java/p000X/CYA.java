package p000X;

/* loaded from: classes6.dex */
public final class CYA {
    public EnumC34131dQ A00;
    public CharSequence A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYA) {
                CYA cya = (CYA) obj;
                if (!C24750yX.areEqual(this.A01, cya.A01) || this.A00 != cya.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A01);
        return (iA03 * 31) + AbstractC165647oU.A08(this.A00);
    }
}
