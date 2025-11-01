package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.72g, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C72g {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, InterfaceC22031AeT interfaceC22031AeT, InterfaceC22044Aeg interfaceC22044Aeg, C46F c46f, InterfaceC22045Aeh interfaceC22045Aeh, C140626hx c140626hx, C0K4 c0k4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        boolean z7;
        boolean zAcD = ((MobileConfigUnsafeContext) c140626hx.A06()).AcD(C1DO.A0A, 36320322220605674L);
        boolean zA01 = ((C1514072p) C272118f.A01(68538)).A01(fbUserSession, c140626hx.A00.BIw());
        C149536xs c149536xs = new C149536xs(new C186578qG(c140626hx, 8));
        C149536xs c149536xs2 = new C149536xs(new C186578qG(c140626hx, 9));
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
        C72q c72q = new C72q(new C149296xU(interfaceC22349AkA.AZ5(), interfaceC22349AkA.Ar1()), "semi_free_messenger_placeholder");
        FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
        C0K4 c0k4AmX = c149256xQ.A0V.AmX();
        C0K4 c0k42 = c149256xQ.A0F;
        C149536xs c149536xs3 = new C149536xs(new C186578qG(c140626hx, 7));
        if (z5) {
            z7 = ((MobileConfigUnsafeContext) c140626hx.A06()).Ac4(36317410237231611L);
        }
        InterfaceC21904AcO interfaceC21904AcOAd1 = interfaceC22349AkA.Ad1();
        InterfaceC22180Ah9 interfaceC22180Ah9 = (InterfaceC22180Ah9) c149256xQ.A03.A00.get();
        InterfaceC22192AhL interfaceC22192AhL = c149256xQ.A0C;
        C24750yX.A0G(fbUserSessionAo4, 1);
        C24750yX.A0G(c0k4AmX, 9);
        C24750yX.A0G(c0k42, 12);
        C24750yX.A0G(interfaceC21904AcOAd1, 19);
        c140626hx.A0C(new C1514272s(fbUserSessionAo4, interfaceC22031AeT, interfaceC22180Ah9, c46f, interfaceC22045Aeh, interfaceC21904AcOAd1, c140626hx, c72q, interfaceC22192AhL, c149536xs, c149536xs2, c149536xs3, c0k4AmX, z3, z, z7, zAcD, z6));
        c140626hx.A0B(new C1514372t(c140626hx, c0k42, z3, z2));
        C186538qC c186538qC = new C186538qC(c140626hx, 0);
        if (zA01) {
            c140626hx.A0C(new C186798qd(1, c140626hx, c149536xs2, fbUserSession, c46f, interfaceC22044Aeg, c186538qC, interfaceC22045Aeh));
            c140626hx.A0B(new C186728qW(10, c140626hx, c0k4, AbstractC272018e.A05(68603)));
        }
        if (z4) {
            c140626hx.A0C(new C186728qW(11, c140626hx, c186538qC, fbUserSession));
            c140626hx.A0B(new C186668qQ(43, fbUserSession, c140626hx));
        }
    }

    public static final void A01(C140626hx c140626hx) {
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        FbUserSession fbUserSessionAo4 = c149256xQ.A0W.Ao4();
        boolean zAcD = ((MobileConfigUnsafeContext) c140626hx.A06()).AcD(C1DO.A0A, 2342163705095209701L);
        C0K4 c0k4 = c149256xQ.A0F;
        A00(fbUserSessionAo4, (C144596p5) AbstractC272018e.A05(67730), new C1513472h(), (C2X9) c149256xQ.A04.A00.get(), (C1513772l) c149256xQ.A02.A00.get(), c140626hx, c0k4, zAcD, true, true, true, true, true);
    }

    public static final void A02(C140626hx c140626hx) {
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        A00(c149256xQ.A0W.Ao4(), (C144596p5) AbstractC272018e.A05(67730), new C1513472h(), null, null, c140626hx, c149256xQ.A0F, true, true, true, true, true, false);
    }
}
