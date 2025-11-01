package p000X;

/* loaded from: classes10.dex */
public abstract class RIM implements InterfaceC55891Rrs {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public boolean A06;

    public long A00(long j) {
        return ((Math.max(0L, j - this.A04) * 8) * 1000000) / this.A00;
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        C53745QaB c53745QaB;
        long j2 = this.A02;
        if (j2 != -1 || this.A06) {
            long j3 = this.A01;
            long jMin = (((j * this.A00) / 8000000) / j3) * j3;
            if (j2 != -1) {
                jMin = Math.min(jMin, j2 - j3);
            }
            long jMax = this.A04 + Math.max(jMin, 0L);
            long jA00 = A00(jMax);
            c53745QaB = new C53745QaB(jA00, jMax);
            if (j2 != -1 && jA00 < j) {
                long j4 = j3 + jMax;
                if (j4 < this.A05) {
                    return C53740Qa6.A00(c53745QaB, A00(j4), j4);
                }
            }
        } else {
            c53745QaB = new C53745QaB(0L, this.A04);
        }
        return new C53740Qa6(c53745QaB, c53745QaB);
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return this.A02 != -1 || this.A06;
    }
}
