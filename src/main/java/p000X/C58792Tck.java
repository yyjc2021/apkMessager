package p000X;

/* renamed from: X.Tck, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58792Tck implements InterfaceC60100U7w {
    public long A00;
    public long A01;

    @Override // p000X.InterfaceC60100U7w
    public void DMe(C1EN c1en) {
        long j = this.A00;
        long j2 = this.A01;
        c1en.A0B(8, 16);
        c1en.A0F(j2);
        c1en.A0F(j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C58792Tck c58792Tck = (C58792Tck) obj;
                if (this.A00 != c58792Tck.A00 || this.A01 != c58792Tck.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        return AnonymousClass002.A02(this.A01, (((int) (j ^ (j >>> 32))) + 31) * 31);
    }

    public String toString() {
        return AbstractC10760Rg.A0w("ArrowBuffer [offset=", ", size=", "]", this.A00, this.A01);
    }
}
