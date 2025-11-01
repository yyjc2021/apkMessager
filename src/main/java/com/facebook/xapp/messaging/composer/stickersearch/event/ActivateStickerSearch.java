package com.facebook.xapp.messaging.composer.stickersearch.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class ActivateStickerSearch implements ActivateEvent {
    public static final List A01 = AbstractC93754aD.A0w();
    public String A00;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.stickersearch.event.ActivateStickerSearch";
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
        return "ActivateStickerSearch";
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean Bl6() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean BlA() {
        return true;
    }
}
