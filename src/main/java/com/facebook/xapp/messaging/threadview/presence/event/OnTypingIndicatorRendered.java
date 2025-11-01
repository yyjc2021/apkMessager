package com.facebook.xapp.messaging.threadview.presence.event;

import java.util.List;
import p000X.C24750yX;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnTypingIndicatorRendered implements InterfaceC872644c {
    public final InterfaceC164647mX A00;
    public final Integer A01;

    public OnTypingIndicatorRendered(InterfaceC164647mX interfaceC164647mX, Integer num) {
        C24750yX.A0G(interfaceC164647mX, 1);
        this.A00 = interfaceC164647mX;
        this.A01 = num;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
