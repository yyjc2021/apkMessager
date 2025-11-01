package com.facebook.xapp.messaging.composer.expandable.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class DrawerExpandStatusChangedEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ DrawerExpandStatusChangedEvent[] A02;
    public static final DrawerExpandStatusChangedEvent A03;
    public static final DrawerExpandStatusChangedEvent A04;
    public final boolean isExpanded;
    public final String traceName = "DrawerExpandStatusChangedEvent";

    static {
        DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = new DrawerExpandStatusChangedEvent("EXPANDED", 0, true);
        A04 = drawerExpandStatusChangedEvent;
        DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent2 = new DrawerExpandStatusChangedEvent("COLLAPSED", 1, false);
        A03 = drawerExpandStatusChangedEvent2;
        DrawerExpandStatusChangedEvent[] drawerExpandStatusChangedEventArr = {drawerExpandStatusChangedEvent, drawerExpandStatusChangedEvent2};
        A02 = drawerExpandStatusChangedEventArr;
        A01 = AbstractC269016z.A00(drawerExpandStatusChangedEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public DrawerExpandStatusChangedEvent(String str, int i, boolean z) {
        this.isExpanded = z;
    }

    public static DrawerExpandStatusChangedEvent valueOf(String str) {
        return (DrawerExpandStatusChangedEvent) Enum.valueOf(DrawerExpandStatusChangedEvent.class, str);
    }

    public static DrawerExpandStatusChangedEvent[] values() {
        return (DrawerExpandStatusChangedEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent";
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
