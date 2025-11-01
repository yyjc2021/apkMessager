package p000X;

import java.io.IOException;

/* loaded from: classes10.dex */
public final class R0A implements InterfaceC164417m8 {
    public final /* synthetic */ C51450OtX A00;

    public R0A(C51450OtX c51450OtX) {
        this.A00 = c51450OtX;
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC4(InterfaceC163397kO interfaceC163397kO, boolean z) {
        this.A00.A0D((R0F) interfaceC163397kO);
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC6(InterfaceC163397kO interfaceC163397kO, long j, long j2) throws C52138Pcm {
        R0F r0f = (R0F) interfaceC163397kO;
        C51450OtX c51450OtX = this.A00;
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(r0f.A01, r0f.A02);
        int i = r0f.A00;
        C6O3 c6o3 = new C6O3(i);
        Object obj = r0f.A04;
        C51450OtX c51450OtX2 = C51450OtX.$redex_init_class;
        C6N1 c6n1 = c51450OtX.A0Q;
        c6n1.A06(new C54214QyS(new C54220QyY(0, c6o3, obj, null), 1));
        c6n1.A04(null, c6o1A0Z, null, i, -1, 0, -9223372036854775807L, -9223372036854775807L);
        C51450OtX.A04(c51450OtX, AnonymousClass001.A07(r0f.A04) - j);
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ C133176Ns CCE(InterfaceC163397kO interfaceC163397kO, IOException iOException, int i, long j, long j2) throws C52138Pcm {
        R0F r0f = (R0F) interfaceC163397kO;
        C51450OtX c51450OtX = this.A00;
        c51450OtX.A0Q.A01(null, AbstractC50864Ofz.A0Z(r0f.A01, r0f.A02), iOException, null, r0f.A00, -1, 0, -9223372036854775807L, -9223372036854775807L, true);
        C51450OtX.A05(c51450OtX, iOException);
        return C133166Nr.A03;
    }

    @Override // p000X.InterfaceC164417m8
    public /* synthetic */ void CCg(InterfaceC163397kO interfaceC163397kO, int i) {
    }
}
