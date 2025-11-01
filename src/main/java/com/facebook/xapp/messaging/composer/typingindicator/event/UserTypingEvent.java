package com.facebook.xapp.messaging.composer.typingindicator.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class UserTypingEvent extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ UserTypingEvent[] A02;
    public static final UserTypingEvent A03;
    public final String traceName = "UserTypingEvent";

    static {
        UserTypingEvent userTypingEvent = new UserTypingEvent();
        A03 = userTypingEvent;
        UserTypingEvent[] userTypingEventArr = {userTypingEvent};
        A02 = userTypingEventArr;
        A01 = AbstractC269016z.A00(userTypingEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public UserTypingEvent() {
        super("INSTANCE", 0);
        this.traceName = "UserTypingEvent";
    }

    public static UserTypingEvent valueOf(String str) {
        return (UserTypingEvent) Enum.valueOf(UserTypingEvent.class, str);
    }

    public static UserTypingEvent[] values() {
        return (UserTypingEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.typingindicator.event.UserTypingEvent";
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
