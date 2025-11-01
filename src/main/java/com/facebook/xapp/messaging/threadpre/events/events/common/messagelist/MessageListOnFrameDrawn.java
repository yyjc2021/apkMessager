package com.facebook.xapp.messaging.threadpre.events.events.common.messagelist;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class MessageListOnFrameDrawn extends PRELoggingEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final Boolean A00;

    public MessageListOnFrameDrawn(Boolean bool, int i) {
        super(i);
        this.A00 = bool;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
