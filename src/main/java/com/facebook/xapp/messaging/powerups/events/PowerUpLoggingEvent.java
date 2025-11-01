package com.facebook.xapp.messaging.powerups.events;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.COM;
import p000X.EnumC113145Sj;

/* loaded from: classes4.dex */
public final class PowerUpLoggingEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public EnumC113145Sj A00;
    public COM A01;
    public ImmutableMap A02;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.powerups.events.PowerUpLoggingEvent";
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
        return "PowerUpLoggingEvent";
    }
}
