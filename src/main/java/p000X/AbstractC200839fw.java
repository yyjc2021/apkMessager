package p000X;

import android.view.View;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.groupvideo.GroupVideoRtcCtaHandler;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.9fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC200839fw {
    public void A01(View view, Message message, String str) {
        C201419hA c201419hAA00;
        String str2;
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            c201419hAA00 = C186968qu.A00();
            c201419hAA00.A01("location", "AbstractGroupRtcCtaHandler");
            str2 = "thread_key_invalid";
        } else {
            C273418w c273418wA00 = C273318u.A00(69495);
            MessengerCallLogProperties messengerCallLogPropertiesA00 = MessengerCallLogProperties.A00(null, null, null, str, null, null, null, null, 0L, this instanceof GroupVideoRtcCtaHandler);
            if (messengerCallLogPropertiesA00 != null) {
                AbstractC165627oS.A0N().A06(new RunnableC21640AUm(view, c273418wA00, messengerCallLogPropertiesA00, threadKey));
                return;
            } else {
                c201419hAA00 = C186968qu.A00();
                c201419hAA00.A01("location", "AbstractGroupRtcCtaHandler");
                str2 = "call_log_properties";
            }
        }
        c201419hAA00.A01(str2, StrictModeDI.empty);
        c201419hAA00.A00();
    }
}
