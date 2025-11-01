package com.facebook.xapp.messaging.composer.chatheads.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class ChatHeadOnContentOpenedEvent extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ChatHeadOnContentOpenedEvent[] A02;
    public static final ChatHeadOnContentOpenedEvent A03;
    public final String traceName = "ChatHeadContentHiddenEvent";

    static {
        ChatHeadOnContentOpenedEvent chatHeadOnContentOpenedEvent = new ChatHeadOnContentOpenedEvent();
        A03 = chatHeadOnContentOpenedEvent;
        ChatHeadOnContentOpenedEvent[] chatHeadOnContentOpenedEventArr = {chatHeadOnContentOpenedEvent};
        A02 = chatHeadOnContentOpenedEventArr;
        A01 = AbstractC269016z.A00(chatHeadOnContentOpenedEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public ChatHeadOnContentOpenedEvent() {
        super("INSTANCE", 0);
        this.traceName = "ChatHeadContentHiddenEvent";
    }

    public static ChatHeadOnContentOpenedEvent valueOf(String str) {
        return (ChatHeadOnContentOpenedEvent) Enum.valueOf(ChatHeadOnContentOpenedEvent.class, str);
    }

    public static ChatHeadOnContentOpenedEvent[] values() {
        return (ChatHeadOnContentOpenedEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.chatheads.event.ChatHeadOnContentOpenedEvent";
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
