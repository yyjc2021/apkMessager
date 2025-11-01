package com.facebook.xapp.messaging.composer.avatar.composertab.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* loaded from: classes4.dex */
public final class ActivateAvatarSticker extends Enum implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivateAvatarSticker[] A02;
    public static final ActivateAvatarSticker A03;
    public final String traceName = "ActivateAvatarSticker";

    static {
        ActivateAvatarSticker activateAvatarSticker = new ActivateAvatarSticker();
        A03 = activateAvatarSticker;
        ActivateAvatarSticker[] activateAvatarStickerArr = {activateAvatarSticker};
        A02 = activateAvatarStickerArr;
        A01 = AbstractC269016z.A00(activateAvatarStickerArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public ActivateAvatarSticker() {
        super("INSTANCE", 0);
        this.traceName = "ActivateAvatarSticker";
    }

    public static ActivateAvatarSticker valueOf(String str) {
        return (ActivateAvatarSticker) Enum.valueOf(ActivateAvatarSticker.class, str);
    }

    public static ActivateAvatarSticker[] values() {
        return (ActivateAvatarSticker[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.avatar.composertab.event.ActivateAvatarSticker";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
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
        return this.traceName;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean Bl6() {
        return true;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean BlA() {
        return false;
    }
}
