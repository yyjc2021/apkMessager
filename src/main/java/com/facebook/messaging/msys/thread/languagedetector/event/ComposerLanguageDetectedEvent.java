package com.facebook.messaging.msys.thread.languagedetector.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class ComposerLanguageDetectedEvent implements ComposerEvent {
    public static final List A01 = AbstractC93754aD.A0x();
    public String A00;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.languagedetector.event.ComposerLanguageDetectedEvent";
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
        return AbstractC93724aA.A00(625);
    }
}
