package com.facebook.messenger.crashloop;

import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;
import p000X.AbstractC93754aD;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class CriticalAuthDataSetter {
    public final Context A00 = C18N.A0D();

    public static final void A00(CriticalAuthDataSetter criticalAuthDataSetter) {
        if (AbstractC93754aD.A0l(66264) != null) {
            Context context = criticalAuthDataSetter.A00;
            String str = ((ViewerContext) AbstractC93754aD.A0l(66264)).mAuthToken;
            C24750yX.A0C(str);
            context.getSharedPreferences("crash_loop_critical_data", 0).edit().putString("auth_token", str).commit();
        }
    }
}
