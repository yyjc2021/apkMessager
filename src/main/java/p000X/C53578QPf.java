package p000X;

/* renamed from: X.QPf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53578QPf {
    public final QPS A00;
    public final Integer A01;
    public final boolean A02;
    public final boolean A03;

    public C53578QPf(QPS qps, Integer num, boolean z, boolean z2) {
        C2N6.A07(num, "caller");
        this.A01 = num;
        this.A02 = z;
        this.A03 = z2;
        this.A00 = qps;
        if (z && qps == null) {
            throw AnonymousClass001.A0O();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53578QPf) {
                C53578QPf c53578QPf = (C53578QPf) obj;
                if (this.A02 != c53578QPf.A02 || this.A03 != c53578QPf.A03 || !C24750yX.areEqual(this.A00, c53578QPf.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A02(AbstractC165647oU.A09(this.A01) + 31, this.A02), this.A03));
    }
}
