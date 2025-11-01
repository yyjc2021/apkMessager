package p000X;

/* renamed from: X.6Ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130886Ds {
    public final Long A00;
    public final Long A01;
    public final String A02;

    public C130886Ds(Long l, Long l2, String str) {
        this.A00 = l;
        this.A01 = l2;
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130886Ds) {
                C130886Ds c130886Ds = (C130886Ds) obj;
                if (!C24750yX.areEqual(this.A00, c130886Ds.A00) || !C24750yX.areEqual(this.A01, c130886Ds.A01) || !C24750yX.areEqual(this.A02, c130886Ds.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }
}
