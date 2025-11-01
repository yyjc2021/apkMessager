package com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C18M;

/* loaded from: classes3.dex */
public final class SearchInConversationQuerySearchStart extends PRELoggingEvent {
    public static final List A03 = AbstractC76803hP.A0L();
    public final ThreadKey A00;
    public final Long A01;
    public final String A02;

    public SearchInConversationQuerySearchStart(ThreadKey threadKey, Long l, String str) {
        super("search_in_conversation_query_search", "_start");
        this.A02 = str;
        this.A01 = l;
        this.A00 = threadKey;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(1144);
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A03;
    }

    public SearchInConversationQuerySearchStart() {
        this(null, null, null);
    }
}
