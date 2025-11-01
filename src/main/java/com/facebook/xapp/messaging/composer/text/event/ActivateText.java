package com.facebook.xapp.messaging.composer.text.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class ActivateText implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivateText[] A02;
    public static final ActivateText A03;
    public static final ActivateText A04;
    public final boolean expandText;
    public final String traceName = "ActivateText";

    static {
        ActivateText activateText = new ActivateText("EXPAND_TEXT", 0, true);
        A04 = activateText;
        ActivateText activateText2 = new ActivateText("DONT_EXPAND_TEXT", 1, false);
        A03 = activateText2;
        ActivateText[] activateTextArr = {activateText, activateText2};
        A02 = activateTextArr;
        A01 = AbstractC269016z.A00(activateTextArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public ActivateText(String str, int i, boolean z) {
        this.expandText = z;
    }

    public static ActivateText valueOf(String str) {
        return (ActivateText) Enum.valueOf(ActivateText.class, str);
    }

    public static ActivateText[] values() {
        return (ActivateText[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.text.event.ActivateText";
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
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean BlA() {
        return true;
    }
}
