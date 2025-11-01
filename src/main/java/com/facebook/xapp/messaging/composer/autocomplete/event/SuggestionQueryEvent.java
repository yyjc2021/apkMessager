package com.facebook.xapp.messaging.composer.autocomplete.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.BTM;

/* loaded from: classes6.dex */
public final class SuggestionQueryEvent implements ComposerEvent {
    public static final List A01 = AbstractC93754aD.A0x();
    public final BTM A00;

    public SuggestionQueryEvent(BTM btm) {
        this.A00 = btm;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionQueryEvent";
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
        return "SuggestionQueryEvent";
    }
}
