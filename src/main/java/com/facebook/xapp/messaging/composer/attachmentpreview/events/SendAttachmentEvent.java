package com.facebook.xapp.messaging.composer.attachmentpreview.events;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes5.dex */
public final class SendAttachmentEvent implements ComposerEvent {
    public static final SendAttachmentEvent A00 = new SendAttachmentEvent();
    public static final List A01 = AbstractC93754aD.A0x();

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.attachmentpreview.events.SendAttachmentEvent";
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
        return "SendAttachmentEvent";
    }
}
