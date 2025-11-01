package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes5.dex */
public final class MessageListRecyclerViewMeasureStart extends PRELoggingStartEvent {
    public static final List A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent", "com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "message_list_recycler_view_measure";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewMeasureStart";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
