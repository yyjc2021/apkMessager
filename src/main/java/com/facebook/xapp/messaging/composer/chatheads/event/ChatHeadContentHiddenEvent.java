package com.facebook.xapp.messaging.composer.chatheads.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

@Deprecated(message = "stax event OnChatHeadContentHiddenEvent")
/* loaded from: classes4.dex */
public final class ChatHeadContentHiddenEvent extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ChatHeadContentHiddenEvent[] A02;
    public static final ChatHeadContentHiddenEvent A03;
    public final String traceName = "ChatHeadContentHiddenEvent";

    static {
        ChatHeadContentHiddenEvent chatHeadContentHiddenEvent = new ChatHeadContentHiddenEvent();
        A03 = chatHeadContentHiddenEvent;
        ChatHeadContentHiddenEvent[] chatHeadContentHiddenEventArr = {chatHeadContentHiddenEvent};
        A02 = chatHeadContentHiddenEventArr;
        A01 = AbstractC269016z.A00(chatHeadContentHiddenEventArr);
        A00 = AbstractC93754aD.A0x();
    }

    public ChatHeadContentHiddenEvent() {
        super("INSTANCE", 0);
        this.traceName = "ChatHeadContentHiddenEvent";
    }

    public static ChatHeadContentHiddenEvent valueOf(String str) {
        return (ChatHeadContentHiddenEvent) Enum.valueOf(ChatHeadContentHiddenEvent.class, str);
    }

    public static ChatHeadContentHiddenEvent[] values() {
        return (ChatHeadContentHiddenEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.chatheads.event.ChatHeadContentHiddenEvent";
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
