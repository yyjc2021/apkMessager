package com.facebook.messaging.bubbles.intent;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C1Ae;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C48202Ak;
import p000X.GPT;

/* loaded from: classes3.dex */
public final class BubblesAppNotificationSettingsIntentHandler {
    public final C273418w A00;
    public final C1Ae A01;

    public BubblesAppNotificationSettingsIntentHandler(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = C273318u.A03(c1Ae.A00.A00, 67037);
    }

    public Intent A00(Context context) {
        if (!((C48202Ak) C273418w.A0D(this.A00)).A00()) {
            C18960nH.A0P("BubblesSettingsIntentHandler", "IntentHandler should not have been invoked for this OS version: %d", AnonymousClass001.A1Z(Build.VERSION.SDK_INT));
            return null;
        }
        C272118f.A01(82921);
        Intent intentA00 = GPT.A00(context);
        intentA00.putExtra("intent_handler_delegate_method", "startNonFacebookActivity");
        return intentA00;
    }
}
