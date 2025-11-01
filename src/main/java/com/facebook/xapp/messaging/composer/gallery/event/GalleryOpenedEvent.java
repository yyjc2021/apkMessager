package com.facebook.xapp.messaging.composer.gallery.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class GalleryOpenedEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public boolean A01 = false;
    public String A00 = "GalleryOpenedEvent";

    public GalleryOpenedEvent() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.gallery.event.GalleryOpenedEvent";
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
        return this.A00;
    }
}
