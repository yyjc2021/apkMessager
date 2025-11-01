package com.facebook.xapp.messaging.threadview.messagelist.event;

import java.util.List;
import java.util.Map;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnNewMessagesRendered implements InterfaceC872644c {
    public final List A00;
    public final Map A01;

    public OnNewMessagesRendered(List list, Map map) {
        this.A00 = list;
        this.A01 = map;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
