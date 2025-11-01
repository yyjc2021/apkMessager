package com.facebook.messaging.business.plugins.adcreation.data;

import android.content.Context;
import android.os.Bundle;
import com.facebook.common.util.TriState;
import p000X.AbstractC272018e;
import p000X.C18N;
import p000X.C272118f;
import p000X.N4N;

/* loaded from: classes9.dex */
public final class MessagingAdsIntentHandler {
    public static final void A00(Context context) {
        C272118f.A01(132537);
        Bundle bundleA0G = C18N.A0G();
        if (((TriState) AbstractC272018e.A05(66263)).asBoolean(false)) {
            bundleA0G.putBoolean("BrowserLiteIntent.EXTRA_LOGCAT", true);
        }
        if (bundleA0G.isEmpty()) {
            bundleA0G = null;
        }
        N4N.A00(context, bundleA0G, "ACTION_CLOSE_BROWSER", true);
    }
}
