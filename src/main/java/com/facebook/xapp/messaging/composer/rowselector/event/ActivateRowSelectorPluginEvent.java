package com.facebook.xapp.messaging.composer.rowselector.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class ActivateRowSelectorPluginEvent implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivateRowSelectorPluginEvent[] A02;
    public static final ActivateRowSelectorPluginEvent A03;
    public final String traceName = "ActivateRowSelectorPluginEvent";

    static {
        ActivateRowSelectorPluginEvent activateRowSelectorPluginEvent = new ActivateRowSelectorPluginEvent();
        A03 = activateRowSelectorPluginEvent;
        ActivateRowSelectorPluginEvent[] activateRowSelectorPluginEventArr = {activateRowSelectorPluginEvent};
        A02 = activateRowSelectorPluginEventArr;
        A01 = AbstractC269016z.A00(activateRowSelectorPluginEventArr);
        A00 = AbstractC93754aD.A0w();
    }

    public static ActivateRowSelectorPluginEvent valueOf(String str) {
        return (ActivateRowSelectorPluginEvent) Enum.valueOf(ActivateRowSelectorPluginEvent.class, str);
    }

    public static ActivateRowSelectorPluginEvent[] values() {
        return (ActivateRowSelectorPluginEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent";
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
