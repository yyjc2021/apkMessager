package com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C0RG;
import p000X.C18M;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class SearchInConversationQuerySearchEnd extends PRELoggingEvent {
    public static final List A02 = AbstractC76803hP.A0L();
    public final int A00;
    public final Integer A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchInConversationQuerySearchEnd(Integer num, int i) {
        super("search_in_conversation_query_search", "_end");
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = i;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(1141);
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }

    public SearchInConversationQuerySearchEnd() {
        this(C0RG.A0Y, 0);
    }
}
