package p000X;

import androidx.media3.common.util.Util;

/* renamed from: X.RIh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54683RIh implements InterfaceC56199Ry0 {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long[] A06;

    @Override // p000X.InterfaceC56199Ry0
    public int Aam() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56199Ry0
    public long AiW() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        C53745QaB c53745QaB;
        if (Bb5()) {
            long j2 = this.A05;
            long jA0G = AbstractC50866Og1.A0G(j, j2);
            double d = (jA0G * 100.0d) / j2;
            double d2 = 0.0d;
            if (d > 0.0d) {
                if (d >= 100.0d) {
                    d2 = 256.0d;
                } else {
                    int i = (int) d;
                    long[] jArr = this.A06;
                    AbstractC116205dI.A02(jArr);
                    double d3 = jArr[i];
                    d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
                }
            }
            long j3 = this.A03;
            c53745QaB = new C53745QaB(jA0G, this.A04 + Math.max(this.A01, Math.min(Math.round((d2 / 256.0d) * j3), j3 - 1)));
        } else {
            c53745QaB = new C53745QaB(0L, this.A04 + this.A01);
        }
        return new C53740Qa6(c53745QaB, c53745QaB);
    }

    @Override // p000X.InterfaceC56199Ry0
    public long BJk(long j) {
        long j2 = j - this.A04;
        if (!Bb5() || j2 <= this.A01) {
            return 0L;
        }
        long[] jArr = this.A06;
        AbstractC116205dI.A02(jArr);
        double d = (j2 * 256.0d) / this.A03;
        int iA07 = Util.A07(jArr, (long) d, true);
        long j3 = this.A05;
        long j4 = (j3 * iA07) / 100;
        long j5 = jArr[iA07];
        int i = iA07 + 1;
        long j6 = (j3 * i) / 100;
        return j4 + Math.round((j5 == (iA07 == 99 ? 256L : jArr[i]) ? 0.0d : (d - j5) / (r6 - j5)) * (j6 - j4));
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return this.A06 != null;
    }
}
