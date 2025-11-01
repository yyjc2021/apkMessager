package p000X;

import java.io.IOException;

/* renamed from: X.Otc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51455Otc extends AbstractC51458Otf {
    public int A00;
    public C132756Mc A01;
    public boolean A02;
    public long A03;

    @Override // p000X.InterfaceC163397kO
    public void AEA() {
    }

    @Override // p000X.InterfaceC163397kO
    public void Bds() {
        InterfaceC55965RtN c54310R0e;
        C54302Qzw c54302Qzw = ((AbstractC51458Otf) this).A02;
        AbstractC116205dI.A02(c54302Qzw);
        c54302Qzw.A00(0L);
        int i = this.A00;
        int i2 = 0;
        while (true) {
            int[] iArr = c54302Qzw.A00;
            if (i2 >= iArr.length) {
                AbstractC116545dq.A03("BaseMediaChunkOutput", AbstractC10760Rg.A0V("Unmatched track of type: ", i));
                c54310R0e = new C54310R0e();
                break;
            } else {
                if (i == iArr[i2]) {
                    c54310R0e = c54302Qzw.A01[i2];
                    break;
                }
                i2++;
            }
        }
        c54310R0e.AVT(this.A01);
        try {
            C6OB c6ob = this.A05;
            long j = this.A03;
            long j2 = c6ob.A03;
            C6OB c6obA00 = c6ob.A00(j, j2 != -1 ? j2 - j : -1L);
            C133246Nz c133246Nz = this.A06;
            long jCf9 = c133246Nz.Cf9(c6obA00);
            if (jCf9 != -1) {
                jCf9 += this.A03;
            }
            C6OG c6og = C6OG.$redex_init_class;
            C6OG c6og2 = new C6OG(c133246Nz, this.A03, jCf9);
            for (int iCtI = 0; iCtI != -1; iCtI = c54310R0e.CtI(c6og2, Integer.MAX_VALUE, true)) {
                this.A03 += iCtI;
            }
            c54310R0e.CtS(null, 1, (int) this.A03, 0, ((R0D) this).A03);
            try {
                c133246Nz.close();
            } catch (IOException unused) {
            }
            this.A02 = true;
        } catch (Throwable th) {
            try {
                this.A06.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }
}
