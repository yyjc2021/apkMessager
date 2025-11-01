package com.facebook.xapp.messaging.composer.activity.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class DestroyActivityEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ DestroyActivityEvent[] A02;
    public static final DestroyActivityEvent A03;
    public final String traceName = "DestroyActivityEvent";

    static {
        DestroyActivityEvent destroyActivityEvent = new DestroyActivityEvent();
        A03 = destroyActivityEvent;
        DestroyActivityEvent[] destroyActivityEventArr = {destroyActivityEvent};
        A02 = destroyActivityEventArr;
        A01 = AbstractC269016z.A00(destroyActivityEventArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static DestroyActivityEvent valueOf(String str) {
        return (DestroyActivityEvent) Enum.valueOf(DestroyActivityEvent.class, str);
    }

    public static DestroyActivityEvent[] values() {
        return (DestroyActivityEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.activity.event.DestroyActivityEvent";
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
