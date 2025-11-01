package com.facebook.xapp.messaging.composer.text.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class TextInputTouchedEvent implements ComposerEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final int A00;

    public TextInputTouchedEvent(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent";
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
        return "TextInputTouchedEvent";
    }
}
