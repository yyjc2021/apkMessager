package com.facebook.messaging.msys.thread.composer.plugin.extensions.events;

import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class ActivateExtension implements ActivateEvent {
    public static final List A01 = AbstractC93754aD.A0w();
    public final ExtensionParams A00;

    public ActivateExtension(ExtensionParams extensionParams) {
        this.A00 = extensionParams;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.composer.plugin.extensions.events.ActivateExtension";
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
        return "ActivateExtension";
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public /* synthetic */ boolean Bl6() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean BlA() {
        return false;
    }
}
