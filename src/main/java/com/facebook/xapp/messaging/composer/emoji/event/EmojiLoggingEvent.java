package com.facebook.xapp.messaging.composer.emoji.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.COO;

/* loaded from: classes4.dex */
public final class EmojiLoggingEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public COO A00;
    public ImmutableMap A01;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.emoji.event.EmojiLoggingEvent";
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
        return "EmojiLoggingEvent";
    }
}
