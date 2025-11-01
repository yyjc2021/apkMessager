package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.business.feedback.model.BusinessResponseFeedbackParams;
import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
public final class G6J {
    public void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, BusinessResponseFeedbackParams businessResponseFeedbackParams, boolean z) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        String str = businessResponseFeedbackParams.A01;
        if (str != null) {
            linkedHashMapA10.put("message_id", str);
        }
        String str2 = businessResponseFeedbackParams.A02;
        if (str2 != null) {
            linkedHashMapA10.put("page_id", str2);
        }
        linkedHashMapA10.put("feedback_type", String.valueOf(1 - businessResponseFeedbackParams.A00.intValue() != 0 ? 0 : 1));
        LEM.A00(context, fbUserSession, new B6F(context, threadKey, businessResponseFeedbackParams, z), (LEM) C272118f.A01(131715), new LEO("com.bloks.www.messenger.commerce.feedback_submit_controller", linkedHashMapA10), C05A.A0E());
    }
}
