package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;

/* renamed from: X.8CF */
/* loaded from: classes5.dex */
public final class C8CF {
    public FbUserSession A00;
    public Runnable A01;
    public final C4EB A02;
    public final C1Ae A03;
    public final C273418w A04 = C273518x.A00(65725);
    public final C273418w A05;
    public final C273418w A06;
    public final C4H8 A07;
    public final Context A08;
    public final InterfaceC09450Kv A09;
    public final InterfaceC09450Kv A0A;

    public C8CF(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A08 = context;
        this.A05 = C27791Ba.A00(context, 65619);
        this.A06 = C273318u.A03(interfaceC76673fl, 16396);
        this.A07 = new C187788sY(this, 2);
        C187628sF c187628sF = new C187628sF(this, 8);
        this.A09 = c187628sF;
        C187628sF c187628sF2 = new C187628sF(this, 9);
        this.A0A = c187628sF2;
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A05.A00.get()));
        c1Dq.A05(c187628sF, "com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
        c1Dq.A05(c187628sF2, "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
        this.A02 = c1Dq.A02();
    }

    public static final void A00(C8CF c8cf) {
        CallModel callModelA01;
        FbUserSession fbUserSession = c8cf.A00;
        if (fbUserSession == null) {
            C78343kV.A03.A06("MultiwayCallLobbyModeManager", "userSession == null, not triggering maybeEndCallIfAlone", C18N.A1Z());
            return;
        }
        InterfaceC76673fl interfaceC76673fl = c8cf.A03.A00.A00;
        if (((C40531pn) ((C49W) C1C7.A03(interfaceC76673fl, fbUserSession, 65713))).A0Q || (callModelA01 = C8QN.A01(((C40561pr) C1C7.A03(interfaceC76673fl, fbUserSession, 68177)).A01())) == null || !C8R2.A0B(callModelA01) || C8R2.A0J(callModelA01) || C8R2.A0I(callModelA01) || C8R2.A0D(callModelA01) || C8R2.A0M(C8QN.A01(((C40561pr) C1C7.A03(interfaceC76673fl, fbUserSession, 68177)).A01()), true) || ((C1GO) C273418w.A0D(c8cf.A04)).A0J()) {
            Runnable runnable = c8cf.A01;
            if (runnable != null) {
                AbstractC93754aD.A0I(c8cf.A06).removeCallbacks(runnable);
            }
            c8cf.A01 = null;
            return;
        }
        if (c8cf.A01 == null) {
            c8cf.A01 = new AS0(fbUserSession, c8cf);
            Handler handlerA0I = AbstractC93754aD.A0I(c8cf.A06);
            Runnable runnable2 = c8cf.A01;
            if (runnable2 == null) {
                throw AnonymousClass001.A0O();
            }
            handlerA0I.postDelayed(runnable2, 120000L);
        }
    }
}
