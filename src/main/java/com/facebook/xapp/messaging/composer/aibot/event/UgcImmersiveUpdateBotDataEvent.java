package com.facebook.xapp.messaging.composer.aibot.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class UgcImmersiveUpdateBotDataEvent implements ComposerEvent {
    public static final List A04 = AbstractC93754aD.A0x();
    public Integer A00;
    public Integer A01;
    public String A02;
    public boolean A03;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveUpdateBotDataEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A04;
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
        return "UgcImmersiveUpdateBotDataEvent";
    }
}
