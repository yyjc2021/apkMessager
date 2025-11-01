package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.64B */
/* loaded from: classes4.dex */
public final class C64B {
    public final C273418w A00;
    public final C1Ae A01;
    public final C273418w A02 = C273518x.A00(65663);

    public C64B(C1Ae c1Ae) {
        this.A01 = c1Ae;
        C273418w c273418wA03 = C273318u.A03(c1Ae.A00.A00, 65552);
        this.A00 = c273418wA03;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c273418wA03.A00.get());
        A02(fbUserSessionA06, C64C.A05, C5U1.A0J);
        A02(fbUserSessionA06, C64C.A03, C5U1.A0E);
        A02(fbUserSessionA06, C64C.A02, C5U1.A0D);
        A02(fbUserSessionA06, C64C.A06, C5U1.A0L);
        C28051Cd c28051Cd = C64C.A04;
        C28061Ce c28061Ce = C5U1.A0I;
        if (A00(this).BRj(c28051Cd)) {
            A04(c28061Ce, C18O.A06(A00(this), c28051Cd));
            AbstractC93754aD.A1G(A00(this), c28051Cd);
        }
        C28051Cd c28051Cd2 = C64C.A00;
        C28061Ce c28061Ce2 = C5U1.A08;
        if (A00(this).BRj(c28051Cd2)) {
            A04(c28061Ce2, C18O.A06(A00(this), c28051Cd2));
            AbstractC93754aD.A1G(A00(this), c28051Cd2);
        }
    }

    public static final FbSharedPreferences A00(C64B c64b) {
        return (FbSharedPreferences) c64b.A02.A00.get();
    }

    public static final C28061Ce A01(FbUserSession fbUserSession, C28061Ce c28061Ce) {
        return C28061Ce.A01.A03(c28061Ce, ((FbUserSessionImpl) fbUserSession).A00);
    }

    private final void A02(FbUserSession fbUserSession, C28051Cd c28051Cd, C28061Ce c28061Ce) {
        if (A00(this).BRj(c28051Cd)) {
            A03(fbUserSession, c28061Ce, C18N.A1W(A00(this), c28051Cd));
            AbstractC93754aD.A1G(A00(this), c28051Cd);
        }
    }

    @NeverInline
    public final void A03(FbUserSession fbUserSession, C28061Ce c28061Ce, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C18N.A1I(A00(this).edit(), A01(fbUserSession, c28061Ce), z);
    }

    @NeverInline
    public final void A04(C28061Ce c28061Ce, long j) {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A00.A00.get());
        C48c c48cEdit = A00(this).edit();
        c48cEdit.CkB(A01(fbUserSessionA06, c28061Ce), j);
        c48cEdit.commit();
    }

    public final boolean A05(FbUserSession fbUserSession, C28061Ce c28061Ce) {
        C24750yX.A0G(fbUserSession, 0);
        return A00(this).Ac7(A01(fbUserSession, c28061Ce), false);
    }
}
