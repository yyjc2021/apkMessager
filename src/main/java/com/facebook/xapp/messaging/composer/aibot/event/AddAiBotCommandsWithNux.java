package com.facebook.xapp.messaging.composer.aibot.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class AddAiBotCommandsWithNux implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public final String A00;
    public final List A01;

    public AddAiBotCommandsWithNux(String str, List list) {
        C24750yX.A0G(list, 1);
        this.A01 = list;
        this.A00 = str;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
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
        return "AddAiBotCommandsWithNux";
    }
}
