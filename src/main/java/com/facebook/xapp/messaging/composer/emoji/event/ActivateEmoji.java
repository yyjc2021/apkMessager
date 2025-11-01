package com.facebook.xapp.messaging.composer.emoji.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* loaded from: classes4.dex */
public final class ActivateEmoji extends Enum implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivateEmoji[] A02;
    public static final ActivateEmoji A03;
    public final String traceName = "ActivateEmoji";

    static {
        ActivateEmoji activateEmoji = new ActivateEmoji("INSTANCE_ROW_SELECTOR", 0);
        A03 = activateEmoji;
        ActivateEmoji[] activateEmojiArr = {activateEmoji, new ActivateEmoji("INSTANCE_MORE_DRAWER", 1)};
        A02 = activateEmojiArr;
        A01 = AbstractC269016z.A00(activateEmojiArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public ActivateEmoji(String str, int i) {
        super(str, i);
        this.traceName = "ActivateEmoji";
    }

    public static ActivateEmoji valueOf(String str) {
        return (ActivateEmoji) Enum.valueOf(ActivateEmoji.class, str);
    }

    public static ActivateEmoji[] values() {
        return (ActivateEmoji[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.emoji.event.ActivateEmoji";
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
    public boolean BAe() {
        return true;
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
