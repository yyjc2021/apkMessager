package com.facebook.xapp.messaging.composer.aibot.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class ActivateAiBotImagineEvent implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivateAiBotImagineEvent[] A02;
    public static final ActivateAiBotImagineEvent A03;
    public final String traceName = "ActivateAiBotImagineEvent";

    static {
        ActivateAiBotImagineEvent activateAiBotImagineEvent = new ActivateAiBotImagineEvent();
        A03 = activateAiBotImagineEvent;
        ActivateAiBotImagineEvent[] activateAiBotImagineEventArr = {activateAiBotImagineEvent};
        A02 = activateAiBotImagineEventArr;
        A01 = AbstractC269016z.A00(activateAiBotImagineEventArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static ActivateAiBotImagineEvent valueOf(String str) {
        return (ActivateAiBotImagineEvent) Enum.valueOf(ActivateAiBotImagineEvent.class, str);
    }

    public static ActivateAiBotImagineEvent[] values() {
        return (ActivateAiBotImagineEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.aibot.event.ActivateAiBotImagineEvent";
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
