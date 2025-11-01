package com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.activesessions;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsActivity;
import p000X.C18N;
import p000X.C273418w;
import p000X.C27602CyP;
import p000X.C34350GJk;
import p000X.TRw;

/* loaded from: classes11.dex */
public final class PrivacySettingsActiveSessionsRow {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    public final C27602CyP A00() {
        C34350GJk c34350GJk = (C34350GJk) C273418w.A0D(this.A02);
        Context context = this.A00;
        String strA0t = C18N.A0t(context, 2132030668);
        String string = context.getString(2132030667);
        return c34350GJk.A01(new Intent(context, (Class<?>) ActiveSessionsActivity.class), TRw.A00(context), null, strA0t, string, "logins");
    }
}
