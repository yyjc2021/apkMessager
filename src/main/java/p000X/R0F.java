package p000X;

import android.net.Uri;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R0F implements InterfaceC163397kO {
    public final int A00;
    public final C6OB A01;
    public final C133246Nz A02;
    public final InterfaceC55612RlZ A03;
    public volatile Object A04;

    public R0F(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, InterfaceC55612RlZ interfaceC55612RlZ, int i) {
        this.A02 = new C133246Nz(interfaceC56106Rw6);
        this.A01 = c6ob;
        this.A00 = i;
        this.A03 = interfaceC55612RlZ;
        C6O1.A03.getAndIncrement();
    }

    @Override // p000X.InterfaceC163397kO
    public final void AEA() {
    }

    @Override // p000X.InterfaceC163397kO
    public final void Bds() throws IOException {
        C133246Nz c133246Nz = this.A02;
        c133246Nz.A00 = 0L;
        C6OB c6ob = this.A01;
        Pd9 pd9 = new Pd9();
        pd9.A03 = false;
        pd9.A02 = false;
        pd9.A00 = c133246Nz;
        pd9.A01 = c6ob;
        pd9.A04 = new byte[1];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            c133246Nz.Cf9(c6ob);
            pd9.A03 = true;
            Uri uriBME = c133246Nz.BME();
            AbstractC116205dI.A01(uriBME);
            this.A04 = this.A03.CgQ(uriBME, pd9);
        } finally {
            try {
                pd9.close();
            } catch (IOException unused) {
            }
        }
    }
}
