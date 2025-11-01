package com.facebook.messaging.notify.plugins.handler.messagereminder;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165617oR;
import p000X.C0LS;
import p000X.C0NL;
import p000X.C133746Pz;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C5JT;
import p000X.ECF;

/* loaded from: classes7.dex */
public final class MessageNotificationSurveyReceiver extends C0LS {
    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) throws Exception {
        boolean zA0V = C24750yX.A0V(context, intent);
        C271918d c271918dA00 = C271918d.A00(100515);
        C27801Bb c27801BbA0U = ECF.A0U(context, 49494);
        String action = intent.getAction();
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(intent.getStringExtra("thread_key"), zA0V);
        if (threadKeyA0Q != null) {
            if ("com.facebook.messaging.notify.plugins.handler.messagereminder.MESSAGE_NOTIF_SURVEY_ACTION_USEFUL".equals(action)) {
                C5JT.A01(threadKeyA0Q, (C5JT) c271918dA00.get(), "notification_useful_action_tapped");
            }
            if ("com.facebook.messaging.notify.plugins.handler.messagereminder.MESSAGE_NOTIF_SURVEY_ACTION_NOT_USEFUL".equals(action)) {
                C5JT.A01(threadKeyA0Q, (C5JT) c271918dA00.get(), "notification_not_useful_action_tapped");
            }
            AbstractC165617oR.A1T((C133746Pz) c27801BbA0U.get(), 2132029326);
        }
    }
}
