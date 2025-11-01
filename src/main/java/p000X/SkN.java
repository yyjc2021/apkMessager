package p000X;

/* loaded from: classes11.dex */
public final class SkN {
    public EnumC56750SUk A00;
    public Boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SkN) {
                SkN skN = (SkN) obj;
                if (this.A00 != skN.A00 || !C24750yX.areEqual(this.A01, skN.A01)) {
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
