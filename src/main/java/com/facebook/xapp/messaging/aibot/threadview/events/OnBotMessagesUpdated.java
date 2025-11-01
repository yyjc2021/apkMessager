package com.facebook.xapp.messaging.aibot.threadview.events;

import java.util.List;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnBotMessagesUpdated implements InterfaceC872644c {
    public final List A00;

    public OnBotMessagesUpdated(List list) {
        this.A00 = list;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
