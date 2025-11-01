package com.facebook.xapp.messaging.composer.suggested.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.COS;

/* loaded from: classes4.dex */
public final class SuggestedGifClickEvent implements ComposerEvent {
    public static final List A04 = AbstractC93754aD.A0x();
    public COS A00;
    public MessengerExternalMediaResource A01;
    public String A02;
    public String A03;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.suggested.event.SuggestedGifClickEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A04;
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
        return "SuggestedGifClickEvent";
    }
}
