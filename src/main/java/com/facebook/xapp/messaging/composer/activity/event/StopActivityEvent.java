package com.facebook.xapp.messaging.composer.activity.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class StopActivityEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ StopActivityEvent[] A02;
    public static final StopActivityEvent A03;
    public final String traceName = "StopActivityEvent";

    static {
        StopActivityEvent stopActivityEvent = new StopActivityEvent();
        A03 = stopActivityEvent;
        StopActivityEvent[] stopActivityEventArr = {stopActivityEvent};
        A02 = stopActivityEventArr;
        A01 = AbstractC269016z.A00(stopActivityEventArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static StopActivityEvent valueOf(String str) {
        return (StopActivityEvent) Enum.valueOf(StopActivityEvent.class, str);
    }

    public static StopActivityEvent[] values() {
        return (StopActivityEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.activity.event.StopActivityEvent";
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
