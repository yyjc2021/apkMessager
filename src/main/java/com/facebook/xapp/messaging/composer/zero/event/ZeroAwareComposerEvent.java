package com.facebook.xapp.messaging.composer.zero.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class ZeroAwareComposerEvent implements ComposerEvent {
    public static final List A03 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final int A00;
    public final ComposerEvent A01;
    public final String A02;

    public ZeroAwareComposerEvent(ComposerEvent composerEvent, String str, int i) {
        C24750yX.A0G(composerEvent, 1);
        this.A01 = composerEvent;
        this.A02 = str;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.zero.event.ZeroAwareComposerEvent";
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
        return "ZeroAwareComposerEvent";
    }
}
