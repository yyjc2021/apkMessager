package p000X;

/* renamed from: X.6DY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DY implements InterfaceC118405he {
    public final int A00;
    public final Long A01;
    public final Long A02;
    public final boolean A03 = true;

    public C6DY(Long l, Long l2, int i) {
        this.A00 = i;
        this.A01 = l;
        this.A02 = l2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6DY) {
                C6DY c6dy = (C6DY) obj;
                if (this.A00 != c6dy.A00 || !C24750yX.areEqual(this.A01, c6dy.A01) || !C24750yX.areEqual(this.A02, c6dy.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A04(this.A01, this.A00 + 31) * 31) + 1231);
    }
}
