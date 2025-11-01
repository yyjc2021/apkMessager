package com.facebook.xapp.messaging.threadview.messagelist.event;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.C24750yX;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnSendingMessageSent implements InterfaceC872644c {
    public final Capabilities A00;
    public final InterfaceC164647mX A01;

    @NeverInline
    public OnSendingMessageSent(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(capabilities, 2);
        this.A01 = interfaceC164647mX;
        this.A00 = capabilities;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
