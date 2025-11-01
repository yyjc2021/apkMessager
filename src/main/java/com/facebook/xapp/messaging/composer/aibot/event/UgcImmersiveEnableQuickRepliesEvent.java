package com.facebook.xapp.messaging.composer.aibot.event;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes6.dex */
public final class UgcImmersiveEnableQuickRepliesEvent implements ComposerEvent {
    public static final List A01 = AbstractC93754aD.A0x();
    public ThreadKey A00;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveEnableQuickRepliesEvent";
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
        return "UgcImmersiveEnableQuickRepliesEvent";
    }
}
