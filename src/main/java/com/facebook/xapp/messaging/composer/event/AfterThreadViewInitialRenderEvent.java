package com.facebook.xapp.messaging.composer.event;

import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class AfterThreadViewInitialRenderEvent implements ComposerEvent {
    public static final List A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.event.AfterThreadViewInitialRenderEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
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
        return "AfterThreadViewInitialRenderEvent";
    }
}
