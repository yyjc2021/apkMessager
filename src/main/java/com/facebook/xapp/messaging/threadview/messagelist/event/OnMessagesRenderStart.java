package com.facebook.xapp.messaging.threadview.messagelist.event;

import java.util.List;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnMessagesRenderStart implements InterfaceC872644c {
    public final List A00;

    public OnMessagesRenderStart(List list) {
        this.A00 = list;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadview.messagelist.event.OnMessagesRenderStart";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
