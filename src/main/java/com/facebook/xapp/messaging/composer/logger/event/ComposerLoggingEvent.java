package com.facebook.xapp.messaging.composer.logger.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.DYb;
import p000X.InterfaceC30057E6u;

/* loaded from: classes6.dex */
public final class ComposerLoggingEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public InterfaceC30057E6u A00;
    public DYb A01;
    public ImmutableMap A02;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.logger.event.ComposerLoggingEvent";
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
        return "ComposerLoggingEvent";
    }
}
