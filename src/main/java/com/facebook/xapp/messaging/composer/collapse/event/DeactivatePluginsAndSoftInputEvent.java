package com.facebook.xapp.messaging.composer.collapse.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DeactivatePluginsAndSoftInputEvent implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ DeactivatePluginsAndSoftInputEvent[] A02;
    public static final DeactivatePluginsAndSoftInputEvent A03;
    public final String traceName = "DeactivatePluginsAndSoftInputEvent";

    static {
        DeactivatePluginsAndSoftInputEvent deactivatePluginsAndSoftInputEvent = new DeactivatePluginsAndSoftInputEvent();
        A03 = deactivatePluginsAndSoftInputEvent;
        DeactivatePluginsAndSoftInputEvent[] deactivatePluginsAndSoftInputEventArr = {deactivatePluginsAndSoftInputEvent};
        A02 = deactivatePluginsAndSoftInputEventArr;
        A01 = AbstractC269016z.A00(deactivatePluginsAndSoftInputEventArr);
        A00 = AbstractC93754aD.A0w();
    }

    public static DeactivatePluginsAndSoftInputEvent valueOf(String str) {
        return (DeactivatePluginsAndSoftInputEvent) Enum.valueOf(DeactivatePluginsAndSoftInputEvent.class, str);
    }

    public static DeactivatePluginsAndSoftInputEvent[] values() {
        return (DeactivatePluginsAndSoftInputEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent";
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
    public /* synthetic */ boolean Bl6() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean BlA() {
        return false;
    }
}
