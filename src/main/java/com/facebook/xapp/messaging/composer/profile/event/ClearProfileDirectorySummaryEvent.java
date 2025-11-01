package com.facebook.xapp.messaging.composer.profile.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ClearProfileDirectorySummaryEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ClearProfileDirectorySummaryEvent[] A02;
    public static final ClearProfileDirectorySummaryEvent A03;
    public final String traceName = "ClearProfileDirectorySummaryEvent";

    static {
        ClearProfileDirectorySummaryEvent clearProfileDirectorySummaryEvent = new ClearProfileDirectorySummaryEvent();
        A03 = clearProfileDirectorySummaryEvent;
        ClearProfileDirectorySummaryEvent[] clearProfileDirectorySummaryEventArr = {clearProfileDirectorySummaryEvent};
        A02 = clearProfileDirectorySummaryEventArr;
        A01 = AbstractC269016z.A00(clearProfileDirectorySummaryEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public static ClearProfileDirectorySummaryEvent valueOf(String str) {
        return (ClearProfileDirectorySummaryEvent) Enum.valueOf(ClearProfileDirectorySummaryEvent.class, str);
    }

    public static ClearProfileDirectorySummaryEvent[] values() {
        return (ClearProfileDirectorySummaryEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.profile.event.ClearProfileDirectorySummaryEvent";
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
