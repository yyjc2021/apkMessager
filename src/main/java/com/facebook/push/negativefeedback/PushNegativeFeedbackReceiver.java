package com.facebook.push.negativefeedback;

import android.content.Context;
import android.content.Intent;
import p000X.AbstractC193689Ce;
import p000X.AbstractServiceC21140rA;
import p000X.C0NL;

/* loaded from: classes4.dex */
public class PushNegativeFeedbackReceiver extends AbstractC193689Ce {
    public PushNegativeFeedbackReceiver() {
        super("PUSH_NEGATIVE_FEEDBACK_SERVICE");
    }

    @Override // p000X.AbstractC193689Ce
    public void A07(Context context, Intent intent, C0NL c0nl, String str) {
        AbstractServiceC21140rA.A01(context, intent, PushNegativeFeedbackFbJobIntentService.class);
    }
}
