package p000X;

/* renamed from: X.6Nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133046Nf {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C132726Lz A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C133046Nf(C132726Lz c132726Lz, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A04 = c132726Lz;
        this.A03 = j;
        this.A02 = j2;
        this.A01 = j3;
        this.A00 = j4;
        this.A06 = z;
        this.A07 = z2;
        this.A08 = z3;
        this.A05 = z4;
    }

    public C133046Nf A00(long j) {
        return j == this.A02 ? this : new C133046Nf(this.A04, this.A03, j, this.A01, this.A00, this.A06, this.A07, this.A08, this.A05);
    }

    public C133046Nf A01(long j) {
        return j == this.A03 ? this : new C133046Nf(this.A04, j, this.A02, this.A01, this.A00, this.A06, this.A07, this.A08, this.A05);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C133046Nf c133046Nf = (C133046Nf) obj;
                if (this.A03 != c133046Nf.A03 || this.A02 != c133046Nf.A02 || this.A01 != c133046Nf.A01 || this.A00 != c133046Nf.A00 || this.A06 != c133046Nf.A06 || this.A07 != c133046Nf.A07 || this.A08 != c133046Nf.A08 || this.A05 != c133046Nf.A05 || !AbstractC57752iI.A00(this.A04, c133046Nf.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((AnonymousClass002.A03(this.A04, 527) + ((int) this.A03)) * 31) + ((int) this.A02)) * 31) + ((int) this.A01)) * 31) + ((int) this.A00)) * 31) + (this.A06 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A08 ? 1 : 0)) * 31) + (this.A05 ? 1 : 0);
    }

    public C133046Nf(C132726Lz c132726Lz, long j, long j2, long j3, long j4, boolean z) {
        this.A04 = c132726Lz;
        this.A03 = j;
        this.A01 = j2;
        this.A02 = j3;
        this.A00 = j4;
        this.A07 = true;
        this.A05 = z;
        this.A06 = false;
        this.A08 = false;
    }
}
