package com.facebook.xapp.messaging.composer.sticker.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.COQ;

/* loaded from: classes4.dex */
public final class StickerLoggingEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public final COQ A00;
    public final ImmutableMap A01;

    @NeverInline
    public StickerLoggingEvent(COQ coq, ImmutableMap immutableMap) {
        this.A00 = coq;
        this.A01 = immutableMap;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent";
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
        return "StickerLoggingEvent";
    }
}
