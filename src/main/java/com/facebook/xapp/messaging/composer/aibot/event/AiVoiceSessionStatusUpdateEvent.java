package com.facebook.xapp.messaging.composer.aibot.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class AiVoiceSessionStatusUpdateEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public final boolean A00;
    public final boolean A01;

    public AiVoiceSessionStatusUpdateEvent(boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent";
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
        return "AiVoiceSessionStatusUpdateEvent";
    }
}
