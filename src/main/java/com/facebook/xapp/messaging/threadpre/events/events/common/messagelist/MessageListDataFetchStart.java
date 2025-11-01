package com.facebook.xapp.messaging.threadpre.events.events.common.messagelist;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class MessageListDataFetchStart extends PRELoggingStartEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent", "com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final String A00;
    public final ThreadKey A01;

    public MessageListDataFetchStart(ThreadKey threadKey, int i) {
        super(i);
        this.A01 = threadKey;
        this.A00 = "message_list_data_fetch";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchStart";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
