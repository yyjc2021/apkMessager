package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;

/* loaded from: classes7.dex */
public abstract class F06 extends LWD {
    public static void A06(ThreadKey threadKey, PRELoggingEvent pRELoggingEvent) {
        C140056gy c140056gyA00 = AbstractC141026ih.A00();
        c140056gyA00.A0C = threadKey.A06.name();
        c140056gyA00.A09 = "chat_head";
        C25W.A01(c140056gyA00, pRELoggingEvent);
    }
}
