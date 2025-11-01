package com.facebook.xapp.messaging.composer.gallery.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class SelectionChangedGalleryEvent implements ComposerEvent {
    public static final List A05 = AbstractC93754aD.A0x();
    public int A00;
    public int A01;
    public GalleryMediaItem A02;
    public Collection A03;
    public boolean A04;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A05;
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
        return "SelectionChangedGalleryEvent";
    }
}
