package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C18M;

/* loaded from: classes5.dex */
public final class PartialFetchThreadListResult extends PRELoggingEvent {
    public static final List A01 = AbstractC76803hP.A0L();
    public final String A00;

    @NeverInline
    public PartialFetchThreadListResult(String str) {
        super("partial_fetch_thread_list_result");
        this.A00 = str;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(1137);
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
