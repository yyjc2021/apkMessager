package com.facebook.xapp.messaging.composer.text.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class TextTabSelectedEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ TextTabSelectedEvent[] A02;
    public static final TextTabSelectedEvent A03;
    public final String traceName = "TextTabSelectedEvent";

    static {
        TextTabSelectedEvent textTabSelectedEvent = new TextTabSelectedEvent();
        A03 = textTabSelectedEvent;
        TextTabSelectedEvent[] textTabSelectedEventArr = {textTabSelectedEvent};
        A02 = textTabSelectedEventArr;
        A01 = AbstractC269016z.A00(textTabSelectedEventArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static TextTabSelectedEvent valueOf(String str) {
        return (TextTabSelectedEvent) Enum.valueOf(TextTabSelectedEvent.class, str);
    }

    public static TextTabSelectedEvent[] values() {
        return (TextTabSelectedEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.text.event.TextTabSelectedEvent";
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
