package com.facebook.zero.easydogfooding;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.AbstractC272018e;
import p000X.AbstractC33495FqY;
import p000X.AbstractC59312mB;
import p000X.AbstractC93734aB;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1Dq;
import p000X.C273418w;
import p000X.C27801Bb;
import p000X.C28051Cd;
import p000X.C28991He;
import p000X.C30201ECu;
import p000X.C35694Gys;
import p000X.C36881iW;
import p000X.C4EB;
import p000X.C4GU;
import p000X.FGQ;
import p000X.GBK;

/* loaded from: classes4.dex */
public final class ZeroEasyDogfoodController implements C4GU {
    public final C273418w A00;
    public final Context A01;
    public final C4EB A02;

    public ZeroEasyDogfoodController() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A02 = AbstractC93734aB.A0N(C1Dq.A00(new C27801Bb(contextA0D, 65619).get()), new C30201ECu(this, 24), "com.facebook.zero.ZERO_RATING_STATE_CHANGED");
        this.A00 = C18N.A0L();
        C273418w.A0B(this.A00).CmX(this, C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0H));
    }

    public static final void A00(ZeroEasyDogfoodController zeroEasyDogfoodController, String str) {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        if (!AbstractC59312mB.A04.A03(fbUserSessionA0K)) {
            C4EB c4eb = zeroEasyDogfoodController.A02;
            if (c4eb.BaV()) {
                c4eb.DGl();
                return;
            }
            return;
        }
        FGQ fgqA00 = AbstractC33495FqY.A00((C36881iW) AbstractC272018e.A05(65997), str);
        fgqA00.BiQ("init_or_refresh_ezdf_point");
        C4EB c4eb2 = zeroEasyDogfoodController.A02;
        if (!c4eb2.BaV()) {
            c4eb2.Cm1();
        }
        C35694Gys.A05.A01(fgqA00, Boolean.valueOf(((FbUserSessionImpl) fbUserSessionA0K).A04), null, null);
        ((GBK) C1C7.A02(null, fbUserSessionA0K, 100710)).A01(fgqA00);
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        A00(this, "shared_pref_changed");
    }
}
