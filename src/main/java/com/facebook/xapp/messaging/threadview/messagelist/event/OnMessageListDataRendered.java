package com.facebook.xapp.messaging.threadview.messagelist.event;

import java.util.List;
import p000X.InterfaceC872644c;

/* loaded from: classes4.dex */
public final class OnMessageListDataRendered implements InterfaceC872644c {
    public final Integer A00;

    public OnMessageListDataRendered(Integer num) {
        this.A00 = num;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }

    public OnMessageListDataRendered() {
        this(null);
    }
}
