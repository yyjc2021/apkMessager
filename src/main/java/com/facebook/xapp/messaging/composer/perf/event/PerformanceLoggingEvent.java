package com.facebook.xapp.messaging.composer.perf.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC187758sT;
import p000X.AbstractC93754aD;

/* loaded from: classes5.dex */
public abstract class PerformanceLoggingEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public final int A00;
    public final int A01;
    public final long A02;

    public PerformanceLoggingEvent(AbstractC187758sT abstractC187758sT) {
        this.A01 = abstractC187758sT.A01;
        this.A00 = abstractC187758sT.A00;
        this.A02 = abstractC187758sT.A02;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent";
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
}
