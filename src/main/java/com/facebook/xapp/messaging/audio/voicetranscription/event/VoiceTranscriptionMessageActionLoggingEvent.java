package com.facebook.xapp.messaging.audio.voicetranscription.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import java.util.Map;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class VoiceTranscriptionMessageActionLoggingEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public Integer A00;
    public String A01;
    public Map A02;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.audio.voicetranscription.event.VoiceTranscriptionMessageActionLoggingEvent";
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
        return "VoiceTranscriptionMessageActionLoggingEvent";
    }
}
