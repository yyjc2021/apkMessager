package com.facebook.messaging.analytics.search.perf.events.messagesearch;

import com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C18M;

/* loaded from: classes5.dex */
public final class TvJumpToMessageCancel extends SearchPreLoggingEvent {
    public static final List A00 = AbstractC16250gj.A1H("com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent");

    public TvJumpToMessageCancel() {
        super(0);
    }

    @Override // com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent
    public String A01() {
        return C18M.A00(2172);
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.search.perf.events.messagesearch.TvJumpToMessageCancel";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
