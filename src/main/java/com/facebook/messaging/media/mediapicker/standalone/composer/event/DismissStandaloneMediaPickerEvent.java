package com.facebook.messaging.media.mediapicker.standalone.composer.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class DismissStandaloneMediaPickerEvent implements ComposerEvent {
    public static final List A00 = AbstractC93754aD.A0x();

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.media.mediapicker.standalone.composer.event.DismissStandaloneMediaPickerEvent";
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
        return "DismissStandaloneMediaPickerEvent";
    }
}
