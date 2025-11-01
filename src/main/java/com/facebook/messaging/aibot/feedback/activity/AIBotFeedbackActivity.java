package com.facebook.messaging.aibot.feedback.activity;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC93724aA;
import p000X.C19p;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40838JUp;

/* loaded from: classes8.dex */
public final class AIBotFeedbackActivity extends FbFragmentActivity {
    public final C273418w A00 = C273518x.A00(66011);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA03 = ((C19p) C273418w.A0D(this.A00)).A03(this);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        AiBotFeedbackParams aiBotFeedbackParams = bundleA0B != null ? (AiBotFeedbackParams) bundleA0B.getParcelable(AbstractC93724aA.A00(964)) : null;
        Bundle bundleA0B2 = AbstractC22356AkH.A0B(this);
        ThreadKey threadKey = bundleA0B2 != null ? (ThreadKey) bundleA0B2.getParcelable("thread_key") : null;
        Bundle bundleA0B3 = AbstractC22356AkH.A0B(this);
        Boolean boolValueOf = bundleA0B3 != null ? Boolean.valueOf(bundleA0B3.getBoolean(AbstractC93724aA.A00(1244))) : null;
        if (aiBotFeedbackParams == null || boolValueOf == null) {
            return;
        }
        ((C40838JUp) AbstractC272018e.A05(66293)).A00(this, fbUserSessionA03, threadKey, aiBotFeedbackParams, true, boolValueOf.booleanValue());
    }
}
