package com.facebook.xapp.messaging.composer.activate.event;

import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class DeactivateAllEvent extends Enum implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ DeactivateAllEvent[] A02;
    public static final DeactivateAllEvent A03;
    public final String traceName = "DeactivateAllEvent";

    static {
        DeactivateAllEvent deactivateAllEvent = new DeactivateAllEvent();
        A03 = deactivateAllEvent;
        DeactivateAllEvent[] deactivateAllEventArr = {deactivateAllEvent};
        A02 = deactivateAllEventArr;
        A01 = AbstractC269016z.A00(deactivateAllEventArr);
        A00 = AbstractC93754aD.A0w();
    }

    public DeactivateAllEvent() {
        super("INSTANCE", 0);
        this.traceName = "DeactivateAllEvent";
    }

    public static DeactivateAllEvent valueOf(String str) {
        return (DeactivateAllEvent) Enum.valueOf(DeactivateAllEvent.class, str);
    }

    public static DeactivateAllEvent[] values() {
        return (DeactivateAllEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent";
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
        return false;
    }
}
