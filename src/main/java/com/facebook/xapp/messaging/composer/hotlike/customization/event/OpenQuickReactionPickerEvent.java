package com.facebook.xapp.messaging.composer.hotlike.customization.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class OpenQuickReactionPickerEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ OpenQuickReactionPickerEvent[] A02;
    public static final OpenQuickReactionPickerEvent A03;
    public static final OpenQuickReactionPickerEvent A04;
    public final String traceName = "OpenQuickReactionPickerEvent";

    static {
        OpenQuickReactionPickerEvent openQuickReactionPickerEvent = new OpenQuickReactionPickerEvent("DEFAULT", 0);
        A03 = openQuickReactionPickerEvent;
        OpenQuickReactionPickerEvent openQuickReactionPickerEvent2 = new OpenQuickReactionPickerEvent("FOCUS_ON_AVATAR", 1);
        A04 = openQuickReactionPickerEvent2;
        OpenQuickReactionPickerEvent[] openQuickReactionPickerEventArr = {openQuickReactionPickerEvent, openQuickReactionPickerEvent2};
        A02 = openQuickReactionPickerEventArr;
        A01 = AbstractC269016z.A00(openQuickReactionPickerEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public OpenQuickReactionPickerEvent(String str, int i) {
    }

    public static OpenQuickReactionPickerEvent valueOf(String str) {
        return (OpenQuickReactionPickerEvent) Enum.valueOf(OpenQuickReactionPickerEvent.class, str);
    }

    public static OpenQuickReactionPickerEvent[] values() {
        return (OpenQuickReactionPickerEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.hotlike.customization.event.OpenQuickReactionPickerEvent";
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
