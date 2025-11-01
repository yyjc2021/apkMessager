package com.facebook.messaging.nativepagereply.savedreplies.mtv.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class ActivateSavedRepliesEvent implements ActivateEvent {
    public static final ActivateSavedRepliesEvent A00 = new ActivateSavedRepliesEvent();
    public static final List A01 = AbstractC93754aD.A0w();

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ActivateSavedRepliesEvent";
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
        return "ActivateBusinessToolsEvent";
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
