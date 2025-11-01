package com.facebook.messaging.msys.thread.writewithai.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C24750yX;
import p000X.C70z;

/* loaded from: classes4.dex */
public final class WriteWithAiLoggingEvent implements ComposerEvent {
    public static final List A01 = AbstractC93754aD.A0x();
    public final C70z A00;

    public WriteWithAiLoggingEvent(C70z c70z) {
        C24750yX.A0G(c70z, 2);
        this.A00 = c70z;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLoggingEvent";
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
        return "WriteWithAiLoggingEvent";
    }
}
