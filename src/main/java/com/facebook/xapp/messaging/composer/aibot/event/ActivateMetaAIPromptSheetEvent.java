package com.facebook.xapp.messaging.composer.aibot.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ActivateMetaAIPromptSheetEvent implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivateMetaAIPromptSheetEvent[] A02;
    public static final ActivateMetaAIPromptSheetEvent A03;
    public final String traceName = "ActivateMetaAIPromptSheetEvent";

    static {
        ActivateMetaAIPromptSheetEvent activateMetaAIPromptSheetEvent = new ActivateMetaAIPromptSheetEvent();
        A03 = activateMetaAIPromptSheetEvent;
        ActivateMetaAIPromptSheetEvent[] activateMetaAIPromptSheetEventArr = {activateMetaAIPromptSheetEvent};
        A02 = activateMetaAIPromptSheetEventArr;
        A01 = AbstractC269016z.A00(activateMetaAIPromptSheetEventArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static ActivateMetaAIPromptSheetEvent valueOf(String str) {
        return (ActivateMetaAIPromptSheetEvent) Enum.valueOf(ActivateMetaAIPromptSheetEvent.class, str);
    }

    public static ActivateMetaAIPromptSheetEvent[] values() {
        return (ActivateMetaAIPromptSheetEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.aibot.event.ActivateMetaAIPromptSheetEvent";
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
