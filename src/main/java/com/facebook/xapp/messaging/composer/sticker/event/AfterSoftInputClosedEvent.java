package com.facebook.xapp.messaging.composer.sticker.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class AfterSoftInputClosedEvent extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ AfterSoftInputClosedEvent[] A02;
    public static final AfterSoftInputClosedEvent A03;
    public final String traceName = "AfterSoftInputClosedEvent";

    static {
        AfterSoftInputClosedEvent afterSoftInputClosedEvent = new AfterSoftInputClosedEvent();
        A03 = afterSoftInputClosedEvent;
        AfterSoftInputClosedEvent[] afterSoftInputClosedEventArr = {afterSoftInputClosedEvent};
        A02 = afterSoftInputClosedEventArr;
        A01 = AbstractC269016z.A00(afterSoftInputClosedEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public AfterSoftInputClosedEvent() {
        super("INSTANCE", 0);
        this.traceName = "AfterSoftInputClosedEvent";
    }

    public static AfterSoftInputClosedEvent valueOf(String str) {
        return (AfterSoftInputClosedEvent) Enum.valueOf(AfterSoftInputClosedEvent.class, str);
    }

    public static AfterSoftInputClosedEvent[] values() {
        return (AfterSoftInputClosedEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.sticker.event.AfterSoftInputClosedEvent";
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
