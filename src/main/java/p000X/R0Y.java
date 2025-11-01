package p000X;

import androidx.media3.common.util.Util;

/* loaded from: classes10.dex */
public final class R0Y implements InterfaceC164077lX {
    public long A00;
    public C52707Prz A01;

    @Override // p000X.InterfaceC164077lX
    public long Aks() {
        long j = this.A01.A07;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / r6.A06;
    }

    @Override // p000X.InterfaceC164077lX
    public C157267Zd BCZ(long j) {
        long j2;
        C52707Prz c52707Prz = this.A01;
        C52429PnA c52429PnA = c52707Prz.A09;
        AbstractC116205dI.A02(c52429PnA);
        long[] jArr = c52429PnA.A01;
        long[] jArr2 = c52429PnA.A00;
        int iA07 = Util.A07(jArr, AbstractC50866Og1.A0G((j * c52707Prz.A06) / 1000000, c52707Prz.A07 - 1), false);
        long j3 = 0;
        if (iA07 == -1) {
            j2 = 0;
        } else {
            j2 = jArr[iA07];
            j3 = jArr2[iA07];
        }
        long j4 = this.A01.A06;
        long j5 = this.A00;
        C53741Qa7 c53741Qa7 = new C53741Qa7((j2 * 1000000) / j4, j5 + j3);
        if (c53741Qa7.A01 == j || iA07 == jArr.length - 1) {
            return new C157267Zd(c53741Qa7, c53741Qa7);
        }
        int i = iA07 + 1;
        return new C157267Zd(c53741Qa7, new C53741Qa7((jArr[i] * 1000000) / j4, j5 + jArr2[i]));
    }

    @Override // p000X.InterfaceC164077lX
    public boolean Bb5() {
        return true;
    }
}
