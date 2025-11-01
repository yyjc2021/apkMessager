package com.facebook.messaging.analytics.search.perf.events.messagesearch;

import com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent;
import java.util.List;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class ThreadViewOpener extends SearchPreLoggingEvent {
    public static final List A01 = SearchPreLoggingEvent.A00();
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadViewOpener(String str, String str2) {
        super(str.hashCode());
        C24750yX.A0G(str, 1);
        this.A00 = str2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.search.perf.events.messagesearch.ThreadViewOpener";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
