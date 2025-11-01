package com.facebook.messaging.filesharing.composer;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.permission.event.NeedsPermissionsEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class FileShareCreation implements ActivateEvent, NeedsPermissionsEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent", "com.facebook.xapp.messaging.composer.permission.event.NeedsPermissionsEvent");
    public final Class A00;

    public FileShareCreation(Class cls) {
        C24750yX.A0G(cls, 1);
        this.A00 = cls;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.filesharing.composer.FileShareCreation";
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
        return "FileShareCreation";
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
