package com.facebook.xapp.messaging.composer.sendlistener.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.InterfaceC163057jp;

/* loaded from: classes4.dex */
public final class SetSendListenerEvent implements ComposerEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final InterfaceC163057jp A00;

    public SetSendListenerEvent(InterfaceC163057jp interfaceC163057jp) {
        this.A00 = interfaceC163057jp;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.sendlistener.event.SetSendListenerEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean B9X() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean BAe() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "SetSendListenerEvent";
    }
}
