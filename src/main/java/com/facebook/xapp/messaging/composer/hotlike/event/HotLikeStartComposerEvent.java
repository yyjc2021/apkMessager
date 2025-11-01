package com.facebook.xapp.messaging.composer.hotlike.event;

import android.graphics.drawable.Drawable;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class HotLikeStartComposerEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public Drawable A00;
    public Emoji A01;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.hotlike.event.HotLikeStartComposerEvent";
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
        return "HotLikeStartComposerEvent";
    }
}
