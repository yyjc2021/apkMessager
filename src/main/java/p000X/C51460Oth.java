package p000X;

import java.io.IOException;

/* renamed from: X.Oth */
/* loaded from: classes10.dex */
public final class C51460Oth extends R0D {
    public InterfaceC55519Rjk A00;
    public long A01;
    public final InterfaceC55607RlU A02;
    public volatile boolean A03;

    public C51460Oth(C132756Mc c132756Mc, InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, InterfaceC55607RlU interfaceC55607RlU, Object obj, int i) {
        super(c132756Mc, interfaceC56106Rw6, c6ob, obj, 2, i, -9223372036854775807L, -9223372036854775807L);
        this.A02 = interfaceC55607RlU;
    }

    @Override // p000X.InterfaceC163397kO
    public void AEA() {
        this.A03 = true;
    }

    @Override // p000X.InterfaceC163397kO
    public void Bds() {
        int iCkf;
        if (this.A01 == 0) {
            this.A02.BTF(this.A00, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            C6OB c6ob = this.A05;
            long j = this.A01;
            long j2 = c6ob.A03;
            C6OB c6obA00 = c6ob.A00(j, j2 != -1 ? j2 - j : -1L);
            C6OG c6og = C6OG.$redex_init_class;
            C133246Nz c133246Nz = this.A06;
            C6OG c6og2 = new C6OG(c133246Nz, c6obA00.A02, c133246Nz.Cf9(c6obA00));
            do {
                try {
                    if (this.A03) {
                        break;
                    }
                    iCkf = ((R0T) this.A02).A03.Ckf(c6og2, R0T.A09);
                    AbstractC116205dI.A06(AbstractC93754aD.A1U(iCkf, 1));
                } finally {
                    this.A01 = c6og2.A02 - c6ob.A02;
                }
            } while (iCkf == 0);
            try {
                c133246Nz.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th) {
            try {
                this.A06.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }
}
