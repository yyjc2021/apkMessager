package com.facebook.messaging.nativepagereply.savedreplies.mtv.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class SavedRepliesAfterSoftInputClosedEvent implements ComposerEvent {
    public static final SavedRepliesAfterSoftInputClosedEvent A00 = new SavedRepliesAfterSoftInputClosedEvent();
    public static final List A01 = AbstractC93754aD.A0x();

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.nativepagereply.savedreplies.mtv.event.SavedRepliesAfterSoftInputClosedEvent";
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
        return AbstractC93724aA.A00(574);
    }
}
