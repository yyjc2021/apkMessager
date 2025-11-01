package com.facebook.messaging.analytics.search.perf.events.messagesearch;

import com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent;
import java.util.List;

/* loaded from: classes2.dex */
public final class TvLoadingIndicatorEnd extends SearchPreLoggingEvent {
    public static final List A00 = SearchPreLoggingEvent.A00();

    public TvLoadingIndicatorEnd() {
        super(0);
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorEnd";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
