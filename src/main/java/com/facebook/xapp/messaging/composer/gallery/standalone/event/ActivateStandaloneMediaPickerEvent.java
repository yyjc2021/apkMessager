package com.facebook.xapp.messaging.composer.gallery.standalone.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.permission.event.NeedsPermissionsEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class ActivateStandaloneMediaPickerEvent implements ActivateEvent, NeedsPermissionsEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent", "com.facebook.xapp.messaging.composer.permission.event.NeedsPermissionsEvent");
    public Class A00;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.gallery.standalone.event.ActivateStandaloneMediaPickerEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }

    @Override // com.facebook.xapp.messaging.composer.permission.event.NeedsPermissionsEvent
    public Class B5F() {
        return this.A00;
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
        return "ActivateStandaloneMediaPickerEvent";
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean Bl6() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean BlA() {
        return false;
    }
}
