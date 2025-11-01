package p000X;

/* loaded from: classes6.dex */
public final class CY8 {
    public EnumC28201Db A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CY8) {
                CY8 cy8 = (CY8) obj;
                if (this.A00 != cy8.A00 || !C24750yX.areEqual(this.A01, cy8.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, AbstractC165647oU.A08(this.A00) + 31);
    }
}
