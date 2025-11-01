package com.facebook.xapp.messaging.composer.send.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.InterfaceC164647mX;

/* loaded from: classes4.dex */
public final class MessageSentEvent implements ComposerEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final InterfaceC164647mX A00;
    public final String A01;

    public MessageSentEvent(InterfaceC164647mX interfaceC164647mX, String str) {
        this.A00 = interfaceC164647mX;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.send.event.MessageSentEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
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
        return "MessageSentEvent";
    }
}
