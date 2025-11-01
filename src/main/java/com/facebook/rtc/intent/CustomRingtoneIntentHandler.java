package com.facebook.rtc.intent;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC272018e;
import p000X.C61612qq;

/* loaded from: classes7.dex */
public final class CustomRingtoneIntentHandler {
    public static final void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        if (threadKey != null) {
            ((C61612qq) AbstractC272018e.A05(16934)).A02(context, fbUserSession, threadKey).A0r().onClick();
        }
    }
}
