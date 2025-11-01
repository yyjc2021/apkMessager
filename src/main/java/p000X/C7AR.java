package p000X;

/* renamed from: X.7AR, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7AR {
    public final long A00;
    public final long A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C7AR(C6LY c6ly) {
        long j = c6ly.A01;
        long j2 = c6ly.A00;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = c6ly.A04;
        this.A03 = c6ly.A03;
        this.A05 = c6ly.A05;
        this.A02 = c6ly.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7AR) {
                C7AR c7ar = (C7AR) obj;
                if (this.A01 != c7ar.A01 || this.A00 != c7ar.A00 || this.A04 != c7ar.A04 || this.A03 != c7ar.A03 || this.A05 != c7ar.A05 || this.A02 != c7ar.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A01(this.A00, AnonymousClass002.A00(this.A01)) + (this.A04 ? 1 : 0)) * 31) + (this.A03 ? 1 : 0)) * 31) + (this.A05 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0);
    }
}
