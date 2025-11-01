package com.facebook.xapp.messaging.composer.text.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class AllowFocusOnTextFieldShowingEvent extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ AllowFocusOnTextFieldShowingEvent[] A02;
    public static final AllowFocusOnTextFieldShowingEvent A03;
    public final String traceName = "AllowFocusOnTextFieldShowingEvent";

    static {
        AllowFocusOnTextFieldShowingEvent allowFocusOnTextFieldShowingEvent = new AllowFocusOnTextFieldShowingEvent();
        A03 = allowFocusOnTextFieldShowingEvent;
        AllowFocusOnTextFieldShowingEvent[] allowFocusOnTextFieldShowingEventArr = {allowFocusOnTextFieldShowingEvent};
        A02 = allowFocusOnTextFieldShowingEventArr;
        A01 = AbstractC269016z.A00(allowFocusOnTextFieldShowingEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public AllowFocusOnTextFieldShowingEvent() {
        super("INSTANCE", 0);
        this.traceName = "AllowFocusOnTextFieldShowingEvent";
    }

    public static AllowFocusOnTextFieldShowingEvent valueOf(String str) {
        return (AllowFocusOnTextFieldShowingEvent) Enum.valueOf(AllowFocusOnTextFieldShowingEvent.class, str);
    }

    public static AllowFocusOnTextFieldShowingEvent[] values() {
        return (AllowFocusOnTextFieldShowingEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.text.event.AllowFocusOnTextFieldShowingEvent";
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
