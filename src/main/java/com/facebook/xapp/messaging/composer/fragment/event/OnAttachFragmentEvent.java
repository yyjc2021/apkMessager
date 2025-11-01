package com.facebook.xapp.messaging.composer.fragment.event;

import androidx.fragment.app.Fragment;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class OnAttachFragmentEvent implements ComposerEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final Fragment A00;

    public OnAttachFragmentEvent(Fragment fragment) {
        this.A00 = fragment;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.fragment.event.OnAttachFragmentEvent";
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
        return "OnAttachFragmentEvent";
    }
}
