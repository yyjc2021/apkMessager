package com.facebook.xapp.messaging.threadpre.events.events.common.messagelist;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC165627oS;

/* loaded from: classes5.dex */
public final class MessageListDataFetchFail extends PRELoggingEvent {
    public static final List A00 = AbstractC165627oS.A18();

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "message_list_data_fetch";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchFail";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
