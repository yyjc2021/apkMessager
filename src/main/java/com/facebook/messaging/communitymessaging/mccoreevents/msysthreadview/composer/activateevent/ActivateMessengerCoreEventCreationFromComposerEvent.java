package com.facebook.messaging.communitymessaging.mccoreevents.msysthreadview.composer.activateevent;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC165617oR;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ActivateMessengerCoreEventCreationFromComposerEvent implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivateMessengerCoreEventCreationFromComposerEvent[] A02;
    public static final ActivateMessengerCoreEventCreationFromComposerEvent A03;
    public final String traceName = "ActivateMessengerCoreEventCreationFromComposerEvent";

    static {
        ActivateMessengerCoreEventCreationFromComposerEvent activateMessengerCoreEventCreationFromComposerEvent = new ActivateMessengerCoreEventCreationFromComposerEvent();
        A03 = activateMessengerCoreEventCreationFromComposerEvent;
        ActivateMessengerCoreEventCreationFromComposerEvent[] activateMessengerCoreEventCreationFromComposerEventArr = {activateMessengerCoreEventCreationFromComposerEvent};
        A02 = activateMessengerCoreEventCreationFromComposerEventArr;
        A01 = AbstractC269016z.A00(activateMessengerCoreEventCreationFromComposerEventArr);
        A00 = AbstractC165617oR.A0y("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static ActivateMessengerCoreEventCreationFromComposerEvent valueOf(String str) {
        return (ActivateMessengerCoreEventCreationFromComposerEvent) Enum.valueOf(ActivateMessengerCoreEventCreationFromComposerEvent.class, str);
    }

    public static ActivateMessengerCoreEventCreationFromComposerEvent[] values() {
        return (ActivateMessengerCoreEventCreationFromComposerEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.communitymessaging.mccoreevents.msysthreadview.composer.activateevent.ActivateMessengerCoreEventCreationFromComposerEvent";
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
