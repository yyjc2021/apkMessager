package com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.privacysettings;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18N;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27602CyP;
import p000X.C34350GJk;
import p000X.Gv5;
import p000X.TRw;

/* loaded from: classes11.dex */
public final class RestrictedListPrivacySettings {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final FbUserSession A03;

    public RestrictedListPrivacySettings(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A00 = C273318u.A00(99787);
        this.A01 = C273318u.A00(147495);
    }

    public final C27602CyP A00() {
        Context context = this.A02;
        String strA0t = C18N.A0t(context, 2132031807);
        String strA0t2 = C18N.A0t(context, 2132031806);
        C273418w.A0G(this.A00);
        return C34350GJk.A00(TRw.A00(context), new Gv5(this, 110), strA0t, strA0t2, "restricted_accounts");
    }
}
