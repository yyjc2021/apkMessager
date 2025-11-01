package com.facebook.messaging.nativepagereply.savedreplies.mtv.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C24750yX;
import p000X.C46118Lqn;

/* loaded from: classes6.dex */
public final class ChangeSavedRepliesModeEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public final C46118Lqn A00;
    public final Integer A01;

    public ChangeSavedRepliesModeEvent(C46118Lqn c46118Lqn, Integer num) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = c46118Lqn;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ChangeSavedRepliesModeEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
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
        return "ChangeSavedRepliesModeEvent";
    }
}
