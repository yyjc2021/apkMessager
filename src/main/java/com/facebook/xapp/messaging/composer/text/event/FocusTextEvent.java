package com.facebook.xapp.messaging.composer.text.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class FocusTextEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ FocusTextEvent[] A02;
    public static final FocusTextEvent A03;
    public final String traceName = "FocusTextEvent";

    static {
        FocusTextEvent focusTextEvent = new FocusTextEvent();
        A03 = focusTextEvent;
        FocusTextEvent[] focusTextEventArr = {focusTextEvent};
        A02 = focusTextEventArr;
        A01 = AbstractC269016z.A00(focusTextEventArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static FocusTextEvent valueOf(String str) {
        return (FocusTextEvent) Enum.valueOf(FocusTextEvent.class, str);
    }

    public static FocusTextEvent[] values() {
        return (FocusTextEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.text.event.FocusTextEvent";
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
