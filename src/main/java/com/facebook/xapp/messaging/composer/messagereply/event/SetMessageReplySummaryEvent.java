package com.facebook.xapp.messaging.composer.messagereply.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.InterfaceC164647mX;

/* loaded from: classes4.dex */
public final class SetMessageReplySummaryEvent implements ComposerEvent {
    public static final List A01 = AbstractC93754aD.A0x();
    public InterfaceC164647mX A00;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.messagereply.event.SetMessageReplySummaryEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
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
        return "SetMessageReplySummaryEvent";
    }
}
