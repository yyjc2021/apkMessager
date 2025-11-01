package p000X;

/* loaded from: classes11.dex */
public final class SkV {
    public EnumC56750SUk A00;
    public Number A01;
    public Number A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SkV) {
                SkV skV = (SkV) obj;
                if (!C24750yX.areEqual(this.A01, skV.A01) || this.A00 != skV.A00 || this.A03 != skV.A03 || !C24750yX.areEqual(this.A02, skV.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02((C2N6.A03(this.A01) * 31) + AbstractC165647oU.A08(this.A00), this.A03));
    }
}
