package com.facebook.messaging.authapplock.plugins.core.privacysettings;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.authapplock.setting.AuthAppLockPreferenceActivity;
import p000X.AbstractC272018e;
import p000X.C18N;
import p000X.C1UO;
import p000X.C272118f;
import p000X.C27602CyP;
import p000X.C34350GJk;
import p000X.TRw;

/* loaded from: classes11.dex */
public final class AppLockPrivacySettings {
    public Context A00;
    public FbUserSession A01;

    public final C27602CyP A00() throws Resources.NotFoundException {
        C34350GJk c34350GJk = (C34350GJk) AbstractC272018e.A05(99787);
        C1UO c1uo = (C1UO) C272118f.A01(67665);
        Context context = this.A00;
        return c34350GJk.A01(new Intent(context, (Class<?>) AuthAppLockPreferenceActivity.class), TRw.A00(context), null, C18N.A0t(context, 2132026106), context.getResources().getString(c1uo.A01() ? 2132030873 : 2132030872), "app_lock");
    }
}
