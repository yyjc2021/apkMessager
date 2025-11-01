package com.facebook.xapp.messaging.composer.send.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC187598s8;

/* loaded from: classes4.dex */
public final class SendMessageEvent implements ComposerEvent {
    public static final List A03 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final AbstractC187598s8 A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public SendMessageEvent(AbstractC187598s8 abstractC187598s8, String str, String str2) {
        this.A00 = abstractC187598s8;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.send.event.SendMessageEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A03;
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
        return "SendMessageEvent";
    }
}
