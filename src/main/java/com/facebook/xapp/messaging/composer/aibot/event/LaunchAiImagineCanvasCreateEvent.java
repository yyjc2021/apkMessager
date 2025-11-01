package com.facebook.xapp.messaging.composer.aibot.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.CKZ;
import p000X.InterfaceC164647mX;

/* loaded from: classes4.dex */
public final class LaunchAiImagineCanvasCreateEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public CKZ A00;
    public InterfaceC164647mX A01;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCanvasCreateEvent";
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
        return "LaunchAiImagineCanvasCreateEvent";
    }
}
