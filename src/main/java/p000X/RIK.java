package p000X;

import androidx.media3.common.util.Util;

/* loaded from: classes10.dex */
public final class RIK implements InterfaceC55891Rrs {
    public long A00;
    public Qj0 A01;

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A01.A02();
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        long j2;
        Qj0 qj0 = this.A01;
        C52502PoU c52502PoU = qj0.A0B;
        AbstractC116205dI.A02(c52502PoU);
        long[] jArr = c52502PoU.A01;
        long[] jArr2 = c52502PoU.A00;
        int iA07 = Util.A07(jArr, AbstractC50866Og1.A0G((j * qj0.A07) / 1000000, qj0.A09 - 1), false);
        long j3 = 0;
        if (iA07 == -1) {
            j2 = 0;
        } else {
            j2 = jArr[iA07];
            j3 = jArr2[iA07];
        }
        long j4 = this.A01.A07;
        long j5 = this.A00;
        C53745QaB c53745QaB = new C53745QaB((j2 * 1000000) / j4, j5 + j3);
        if (c53745QaB.A01 == j || iA07 == jArr.length - 1) {
            return new C53740Qa6(c53745QaB, c53745QaB);
        }
        int i = iA07 + 1;
        return C53740Qa6.A00(c53745QaB, (jArr[i] * 1000000) / j4, j5 + jArr2[i]);
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return true;
    }
}
