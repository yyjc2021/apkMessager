package com.facebook.xapp.messaging.composer.emoji.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class EndEmojiBackPressEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EndEmojiBackPressEvent[] A02;
    public static final EndEmojiBackPressEvent A03;
    public final String traceName = "EndEmojiBackPressEvent";

    static {
        EndEmojiBackPressEvent endEmojiBackPressEvent = new EndEmojiBackPressEvent();
        A03 = endEmojiBackPressEvent;
        EndEmojiBackPressEvent[] endEmojiBackPressEventArr = {endEmojiBackPressEvent};
        A02 = endEmojiBackPressEventArr;
        A01 = AbstractC269016z.A00(endEmojiBackPressEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public static EndEmojiBackPressEvent valueOf(String str) {
        return (EndEmojiBackPressEvent) Enum.valueOf(EndEmojiBackPressEvent.class, str);
    }

    public static EndEmojiBackPressEvent[] values() {
        return (EndEmojiBackPressEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.emoji.event.EndEmojiBackPressEvent";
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
}
