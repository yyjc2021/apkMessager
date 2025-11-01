package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC165627oS;

/* loaded from: classes5.dex */
public final class ChatHeadThreadViewFragmentBubbleContentViewOnBeforeContentShown extends PRELoggingEvent {
    public static final List A00 = AbstractC165627oS.A18();

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "chat_head_on_before_content_shown";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnBeforeContentShown";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
