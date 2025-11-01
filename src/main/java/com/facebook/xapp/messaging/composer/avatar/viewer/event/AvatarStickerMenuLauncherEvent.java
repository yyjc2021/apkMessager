package com.facebook.xapp.messaging.composer.avatar.viewer.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes5.dex */
public final class AvatarStickerMenuLauncherEvent implements ComposerEvent {
    public static final List A05 = AbstractC93754aD.A0x();
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.avatar.viewer.event.AvatarStickerMenuLauncherEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A05;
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
        return "AvatarStickerMenuLauncherEvent";
    }
}
