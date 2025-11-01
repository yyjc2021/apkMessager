package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Mw */
/* loaded from: classes5.dex */
public final class C196279Mw extends C1H4 {
    public C29X A00;
    public MigColorScheme A01;
    public boolean A02;

    public C196279Mw(C29X c29x, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        this.A01 = migColorScheme;
        this.A02 = z;
        this.A00 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        InterfaceC22141AgR interfaceC22141AgR = (InterfaceC22141AgR) C2J4.A00(c479229a, new C22462Am2(this, 23), new Object[]{this.A01});
        InterfaceC22054Aeq interfaceC22054Aeq = (InterfaceC22054Aeq) C188018sx.A01(c479229a, this, new Object[0], 3);
        boolean z = !this.A02;
        C29X c29x = this.A00;
        C18P.A1I(interfaceC22141AgR, interfaceC22054Aeq);
        C9L7 c9l7 = new C9L7();
        c9l7.A01 = interfaceC22141AgR;
        c9l7.A02 = interfaceC22054Aeq;
        c9l7.A03 = z;
        c9l7.A00 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9l7;
    }
}
