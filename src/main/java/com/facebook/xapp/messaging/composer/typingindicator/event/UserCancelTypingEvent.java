package com.facebook.xapp.messaging.composer.typingindicator.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* loaded from: classes4.dex */
public final class UserCancelTypingEvent extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ UserCancelTypingEvent[] A02;
    public static final UserCancelTypingEvent A03;
    public final String traceName = "UserCancelTypingEvent";

    static {
        UserCancelTypingEvent userCancelTypingEvent = new UserCancelTypingEvent();
        A03 = userCancelTypingEvent;
        UserCancelTypingEvent[] userCancelTypingEventArr = {userCancelTypingEvent};
        A02 = userCancelTypingEventArr;
        A01 = AbstractC269016z.A00(userCancelTypingEventArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public UserCancelTypingEvent() {
        super("INSTANCE", 0);
        this.traceName = "UserCancelTypingEvent";
    }

    public static UserCancelTypingEvent valueOf(String str) {
        return (UserCancelTypingEvent) Enum.valueOf(UserCancelTypingEvent.class, str);
    }

    public static UserCancelTypingEvent[] values() {
        return (UserCancelTypingEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.typingindicator.event.UserCancelTypingEvent";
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
