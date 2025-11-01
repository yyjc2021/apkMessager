package com.facebook.xapp.messaging.threadpre.events.events.common.messagelist;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class MessageListOnDataRendered extends PRELoggingEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final Boolean A00;
    public final boolean A01;

    public MessageListOnDataRendered(Boolean bool, int i, boolean z) {
        super(i);
        this.A00 = bool;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
