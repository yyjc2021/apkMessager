package com.facebook.messaging.composer.stax.edit.event;

import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class InitiateMessageEditingEvent implements ComposerEvent {
    public static final List A01 = AbstractC93754aD.A0x();
    public Message A00;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.composer.stax.edit.event.InitiateMessageEditingEvent";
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
        return "InitiateMessageEditingEvent";
    }
}
