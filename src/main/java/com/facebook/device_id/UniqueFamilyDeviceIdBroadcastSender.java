package com.facebook.device_id;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.AbstractC114215Xq;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1G6;
import p000X.C1QN;
import p000X.C1Vd;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C28601Fl;

/* loaded from: classes2.dex */
public final class UniqueFamilyDeviceIdBroadcastSender {
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A03 = C273518x.A00(65571);
    public final C273418w A04 = C273518x.A00(65566);
    public final C273418w A01 = C273318u.A00(66752);

    public final void A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A04.A00;
        if (((C28601Fl) c0m4.get()).A08() || ((C28601Fl) c0m4.get()).A09()) {
            int iA00 = C1Vd.A00(AbstractC114215Xq.A00, C1CO.A08(), 604800);
            C0M4 c0m42 = this.A02.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
            C28051Cd c28051Cd = C1QN.A02;
            long jA06 = C18O.A06(fbSharedPreferencesA0R, c28051Cd);
            C0M4 c0m43 = this.A00.A00;
            if (C18P.A0F(c0m43) - jA06 > iA00 * 1000) {
                ((C1G6) C273418w.A0D(this.A03)).A03();
                if (((C28601Fl) c0m4.get()).A08()) {
                    C18P.A13(c0m43, C18P.A0U(c0m42), c28051Cd);
                }
                if (((C28601Fl) c0m4.get()).A09()) {
                    C18P.A13(c0m43, C18P.A0U(c0m42), C1QN.A07);
                }
            }
        }
    }
}
