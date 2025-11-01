package com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.securityalerts;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;
import p000X.C18N;
import p000X.C18P;
import p000X.C1XP;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27602CyP;
import p000X.C34350GJk;
import p000X.TRw;

/* loaded from: classes11.dex */
public final class PrivacySettingsSecurityAlertsRow {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final FbUserSession A03;

    public PrivacySettingsSecurityAlertsRow(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A01 = C273318u.A00(68005);
        this.A00 = C273318u.A00(99787);
    }

    public final C27602CyP A00() {
        C273418w.A0G(this.A01);
        boolean zA01 = C1XP.A01();
        Context context = this.A02;
        String string = context.getString(zA01 ? 2132030663 : 2132030665);
        C24750yX.A0F(string);
        return ((C34350GJk) C273418w.A0D(this.A00)).A01(new Intent(context, (Class<?>) SecurityAlertsActivity.class), TRw.A00.A01(context), null, C18N.A0t(context, 2132030666), string, "security_alerts");
    }
}
