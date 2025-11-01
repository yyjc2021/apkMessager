package com.facebook.messaging.analytics.search.perf.events.messagesearch;

import com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent;
import java.util.List;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class MessagePkFetchEnd extends SearchPreLoggingEvent {
    public static final List A02 = SearchPreLoggingEvent.A00();
    public final Long A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessagePkFetchEnd(String str, Long l) {
        super(str.hashCode());
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = l;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchEnd";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
