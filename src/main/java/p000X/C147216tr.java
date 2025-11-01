package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.feedback.activity.AIBotFeedbackActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import java.util.LinkedHashMap;

/* renamed from: X.6tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147216tr {
    public final Context A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C147216tr(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = C273318u.A00(66293);
    }

    public final void A00(ThreadKey threadKey, AiBotFeedbackParams aiBotFeedbackParams, boolean z) {
        C24750yX.A0G(aiBotFeedbackParams, 0);
        C0M4 c0m4 = this.A01.A00;
        c0m4.get();
        Context context = this.A00;
        FbUserSession fbUserSession = this.A02;
        HXU.A00(context);
        if (!AbstractC31971Xk.A00(context)) {
            ((C40838JUp) c0m4.get()).A00(context, fbUserSession, threadKey, aiBotFeedbackParams, false, z);
            return;
        }
        C06I c06i = (C06I) C272118f.A01(3);
        Intent intentA0E = C18N.A0E(context, AIBotFeedbackActivity.class);
        intentA0E.putExtra("arg_bot_feedback_params", aiBotFeedbackParams);
        intentA0E.putExtra("thread_key", threadKey);
        intentA0E.putExtra("is_last_bot_response", z);
        c06i.A06().A0B(context, intentA0E);
    }

    public final void A01(ThreadKey threadKey, AiBotFeedbackParams aiBotFeedbackParams, boolean z) {
        C273418w.A0G(this.A01);
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("bot_response_id", aiBotFeedbackParams.A02);
        String str = aiBotFeedbackParams.A01;
        if (str != null) {
            linkedHashMapA10.put("bot_id", str);
        }
        Integer num = aiBotFeedbackParams.A00;
        if (num != null) {
            linkedHashMapA10.put("entry_point", String.valueOf(AbstractC40476JFv.A00(num)));
        }
        LEO leo = new LEO("com.bloks.www.messenger.aibot.good_feedback_submit_controller", linkedHashMapA10);
        LEM.A00(context, fbUserSession, new B6E(context, threadKey, aiBotFeedbackParams, z), (LEM) C272118f.A01(131715), leo, C05A.A0E());
    }
}
