package com.facebook.xapp.messaging.composer.edit.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class CancelMessageEditEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ CancelMessageEditEvent[] A02;
    public static final CancelMessageEditEvent A03;
    public final String traceName = "CancelMessageEditEvent";

    static {
        CancelMessageEditEvent cancelMessageEditEvent = new CancelMessageEditEvent();
        A03 = cancelMessageEditEvent;
        CancelMessageEditEvent[] cancelMessageEditEventArr = {cancelMessageEditEvent};
        A02 = cancelMessageEditEventArr;
        A01 = AbstractC269016z.A00(cancelMessageEditEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public static CancelMessageEditEvent valueOf(String str) {
        return (CancelMessageEditEvent) Enum.valueOf(CancelMessageEditEvent.class, str);
    }

    public static CancelMessageEditEvent[] values() {
        return (CancelMessageEditEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.edit.event.CancelMessageEditEvent";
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
