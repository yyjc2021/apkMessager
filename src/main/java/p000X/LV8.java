package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LV8 extends NH4 implements InterfaceC50583Oaz {
    public C49040NfW A00;

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onPageInteractive(LVK lvk, long j) {
        C24750yX.A0G(lvk, 0);
        MWN mwn = lvk.A0B;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A01;
        Context contextA03 = lvk.A03();
        C49054Nfk c49054Nfk = new C49054Nfk();
        c49054Nfk.A00 = contextA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mwn.A00(null, c49054Nfk, num, num2);
    }
}
