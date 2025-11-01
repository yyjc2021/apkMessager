package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.24L */
/* loaded from: classes2.dex */
public final class C24L {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03 = C273518x.A00(131140);
    public final boolean A04;
    public final C1Ae A05;
    public final C24M A06;

    public C24L(C1Ae c1Ae) {
        this.A05 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = C273318u.A03(interfaceC76673fl, 66026);
        this.A01 = C273518x.A00(67365);
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        double dAkJ = ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37168363518100219L);
        C24M c24m = new C24M();
        c24m.A01 = true;
        c24m.A02 = "gatekeeper_store_migration_session_based.messenger_chat_heads_android";
        c24m.A03 = true;
        c24m.A00 = dAkJ;
        this.A06 = c24m;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1doA01 = C1DO.A01(new C1DO());
        c1doA01.A03 = c24m;
        this.A04 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcE(c1doA01, 2342166947801289684L, true);
    }
}
