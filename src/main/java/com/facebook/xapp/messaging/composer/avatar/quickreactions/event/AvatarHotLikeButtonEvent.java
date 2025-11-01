package com.facebook.xapp.messaging.composer.avatar.quickreactions.event;

import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class AvatarHotLikeButtonEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public Sticker A00;
    public Emoji A01;
    public String A02;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarHotLikeButtonEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A03;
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
        return "AvatarHotLikeButtonEvent";
    }
}
