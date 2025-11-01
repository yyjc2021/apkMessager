package p000X;

import androidx.media3.common.util.Util;

/* renamed from: X.RIg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54682RIg implements InterfaceC56199Ry0 {
    public int A00;
    public long A01;
    public long A02;
    public long[] A03;
    public long[] A04;

    @Override // p000X.InterfaceC56199Ry0
    public int Aam() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56199Ry0
    public long AiW() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        long[] jArr = this.A04;
        int iA07 = Util.A07(jArr, j, true);
        long j2 = jArr[iA07];
        long[] jArr2 = this.A03;
        C53745QaB c53745QaB = new C53745QaB(j2, jArr2[iA07]);
        if (c53745QaB.A01 >= j || iA07 == jArr.length - 1) {
            return new C53740Qa6(c53745QaB, c53745QaB);
        }
        int i = iA07 + 1;
        return C53740Qa6.A00(c53745QaB, jArr[i], jArr2[i]);
    }

    @Override // p000X.InterfaceC56199Ry0
    public long BJk(long j) {
        return this.A04[Util.A07(this.A03, j, true)];
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return true;
    }
}
