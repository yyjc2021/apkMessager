package com.facebook.xapp.messaging.publicchats.prompt.composer.events;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC165617oR;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ActivatePromptCreationEvent implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivatePromptCreationEvent[] A02;
    public static final ActivatePromptCreationEvent A03;
    public final String traceName = "ActivatePromptCreationEvent";

    static {
        ActivatePromptCreationEvent activatePromptCreationEvent = new ActivatePromptCreationEvent();
        A03 = activatePromptCreationEvent;
        ActivatePromptCreationEvent[] activatePromptCreationEventArr = {activatePromptCreationEvent};
        A02 = activatePromptCreationEventArr;
        A01 = AbstractC269016z.A00(activatePromptCreationEventArr);
        A00 = AbstractC165617oR.A0y("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static ActivatePromptCreationEvent valueOf(String str) {
        return (ActivatePromptCreationEvent) Enum.valueOf(ActivatePromptCreationEvent.class, str);
    }

    public static ActivatePromptCreationEvent[] values() {
        return (ActivatePromptCreationEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.publicchats.prompt.composer.events.ActivatePromptCreationEvent";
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
