package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.21G */
/* loaded from: classes2.dex */
public final class C21G {
    public final C16390h0 A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public C21G() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = contextA00;
        this.A02 = C273518x.A00(131141);
        this.A00 = C16320gt.A01(contextA00);
        this.A01 = C273518x.A00(99780);
        this.A04 = C273318u.A00(68509);
        this.A03 = C273518x.A00(98835);
    }

    private final boolean A00() {
        return C273418w.A0D(this.A02) == C02P.A0D ? ((GKB) C273418w.A0D(this.A03)).A01() : C18N.A1X(C1CO.A08(), 36311148172741410L) || !(GKB.A00((GKB) C273418w.A0D(((C33955Fyo) C273418w.A0D(this.A01)).A00)) ^ true);
    }

    public final boolean A01() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A04.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        return false;
    }

    public final boolean A02() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (this.A02.A00.get() == C02P.A0D && A00() && this.A00.A6d) {
            return true;
        }
        this.A04.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        return false;
    }

    public final boolean A03() {
        C1BN.A0C();
        return C273418w.A0D(this.A02) == C02P.A0D && A00() && this.A00.A6f;
    }

    public final boolean A04(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return this.A02.A00.get() == C02P.A0D && A00() && this.A00.A6e;
    }
}
