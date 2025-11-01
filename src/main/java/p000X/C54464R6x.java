package p000X;

import android.os.Handler;

/* renamed from: X.R6x */
/* loaded from: classes10.dex */
public final class C54464R6x implements InterfaceC55688Rmp, InterfaceC55790Rpg {
    public int A00;
    public int A01;
    public int A02;
    public Handler A03;
    public InterfaceC56148Rwn A04;
    public InterfaceC56158Rwx A05;
    public InterfaceC56152Rwr A06;
    public InterfaceC22331Ajs A07;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c A[PHI: r1
      0x001c: PHI (r1v3 int) = (r1v2 int), (r1v5 int) binds: [B:17:0x0016, B:19:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC55790Rpg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A7D(InterfaceC55622Rlk interfaceC55622Rlk, Object obj) {
        C53777Qau c53777Qau = (C53777Qau) obj;
        if (c53777Qau != null) {
            c53777Qau.A07 = -this.A00;
            c53777Qau.A08 = 1;
            int iAoS = (int) this.A07.AoS(31);
            int i = 3;
            if (iAoS != 3) {
                i = 4;
                int i2 = iAoS == 4 ? i : 2;
                c53777Qau.A0A = i2;
                this.A06.A7E(new C54459R6s(interfaceC55622Rlk, this), c53777Qau);
            }
        }
        this.A04.CPH(new AHI());
    }

    @Override // p000X.InterfaceC55688Rmp
    public void CIt(int i, int i2, int i3, int i4) {
        this.A00 = i4;
        this.A02 = i;
        this.A01 = i2;
    }

    @Override // p000X.InterfaceC55790Rpg
    public /* bridge */ /* synthetic */ void CpL(Object obj) {
        C53777Qau c53777Qau = (C53777Qau) obj;
        if (c53777Qau != null) {
            this.A06.CpK(c53777Qau);
        }
        this.A04.CPH(new AHJ());
    }
}
