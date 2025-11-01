package p000X;

import androidx.media3.common.util.Util;

/* loaded from: classes10.dex */
public final class RIQ implements InterfaceC55891Rrs {
    public final int A00;
    public final PrC A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public RIQ(PrC prC, int i, long j, long j2) {
        this.A01 = prC;
        this.A00 = i;
        this.A04 = j;
        long j3 = (j2 - j) / prC.A01;
        this.A02 = j3;
        this.A03 = Util.A0D(j3 * i, prC.A02);
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        PrC prC = this.A01;
        long j2 = prC.A02;
        long j3 = this.A00;
        long j4 = this.A02 - 1;
        long jA0G = AbstractC50866Og1.A0G((j2 * j) / (j3 * 1000000), j4);
        long j5 = this.A04;
        long j6 = prC.A01;
        long jA0D = Util.A0D(jA0G * j3, j2);
        C53745QaB c53745QaB = new C53745QaB(jA0D, j5 + (j6 * jA0G));
        if (jA0D >= j || jA0G == j4) {
            return new C53740Qa6(c53745QaB, c53745QaB);
        }
        long j7 = jA0G + 1;
        return C53740Qa6.A00(c53745QaB, Util.A0D(j7 * j3, prC.A02), j5 + (j6 * j7));
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return true;
    }
}
