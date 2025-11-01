package com.facebook.messaging.bubbles.plugins.core.threadviewsurfaceoptions;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bubbles.inbox.activity.BubblesInboxActivity;
import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass039;
import p000X.C06I;
import p000X.C112495Pa;
import p000X.C18M;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4CF;
import p000X.ECG;
import p000X.ECI;

/* loaded from: classes7.dex */
public abstract class BubblesThreadViewUpButtonHandler {
    public static final C273418w A00 = C273518x.A00(82835);

    public static final boolean A00(Context context, FbUserSession fbUserSession) {
        Intent intentA0A;
        boolean zA0V = C24750yX.A0V(context, fbUserSession);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 67037);
        int iA00 = ((BubblesSettingsManager) C272118f.A01(98885)).A00();
        C4CF c4cf = (C4CF) AnonymousClass039.A00(context, C4CF.class);
        ThreadKey threadKeyAi0 = c4cf != null ? c4cf.Ai0() : null;
        if (iA00 != 2 ? !(iA00 == zA0V && C18N.A1X(ECG.A0e(c271918dA0J), 36312801732204312L)) : !C18N.A1X(ECG.A0e(c271918dA0J), 36312801732269849L)) {
            if (threadKeyAi0 != null) {
                ((C112495Pa) C273418w.A0D(A00)).A05(fbUserSession, threadKeyAi0, "navigate_to_app_inbox_from_thread");
            }
            intentA0A = AbstractC93734aB.A0D(AbstractC93734aB.A0G("fb-messenger://threads"));
        } else {
            intentA0A = ECI.A0A(context, threadKeyAi0, BubblesInboxActivity.class);
            intentA0A.putExtra(C18M.A00(19), zA0V);
        }
        return ((C06I) C272118f.A01(3)).A06().A0B(context, intentA0A);
    }
}
