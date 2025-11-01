package com.facebook.xapp.messaging.composer.sticker.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class OpenToStickerPackEvent implements ComposerEvent {
    public static final List A04 = AbstractC93754aD.A0x();
    public final Integer A00;
    public final Integer A01;
    public final String A02;
    public final String A03;

    public OpenToStickerPackEvent(Integer num, Integer num2, String str, String str2) {
        this.A00 = num;
        this.A01 = num2;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.sticker.event.OpenToStickerPackEvent";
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
        return "OpenToStickerPackEvent";
    }
}
