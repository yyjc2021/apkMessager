package p000X;

/* renamed from: X.SRy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56695SRy extends AbstractC56954SbO {
    public int A00;
    public String A01;
    public boolean A02;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC56954SbO) {
                C56695SRy c56695SRy = (C56695SRy) ((AbstractC56954SbO) obj);
                if (!this.A01.equals(c56695SRy.A01) || this.A02 != c56695SRy.A02 || this.A00 != c56695SRy.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.A01.hashCode() ^ 1000003) * 1000003) ^ (true != this.A02 ? 1237 : 1231)) * 1000003) ^ this.A00;
    }

    public final String toString() {
        return C18O.A0n(AbstractC56226RyZ.A0g(this.A01, this.A00, this.A02));
    }
}
