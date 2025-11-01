package com.facebook.xapp.messaging.composer.messagereply.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class ClearMessageReplySummaryEvent extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ClearMessageReplySummaryEvent[] A02;
    public static final ClearMessageReplySummaryEvent A03;
    public final String traceName = "ClearMessageReplySummaryEvent";

    static {
        ClearMessageReplySummaryEvent clearMessageReplySummaryEvent = new ClearMessageReplySummaryEvent();
        A03 = clearMessageReplySummaryEvent;
        ClearMessageReplySummaryEvent[] clearMessageReplySummaryEventArr = {clearMessageReplySummaryEvent};
        A02 = clearMessageReplySummaryEventArr;
        A01 = AbstractC269016z.A00(clearMessageReplySummaryEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public ClearMessageReplySummaryEvent() {
        super("INSTANCE", 0);
        this.traceName = "ClearMessageReplySummaryEvent";
    }

    public static ClearMessageReplySummaryEvent valueOf(String str) {
        return (ClearMessageReplySummaryEvent) Enum.valueOf(ClearMessageReplySummaryEvent.class, str);
    }

    public static ClearMessageReplySummaryEvent[] values() {
        return (ClearMessageReplySummaryEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent";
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
