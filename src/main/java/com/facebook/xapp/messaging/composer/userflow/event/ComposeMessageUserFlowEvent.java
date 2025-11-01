package com.facebook.xapp.messaging.composer.userflow.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C80L;

/* loaded from: classes5.dex */
public final class ComposeMessageUserFlowEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public final C80L A00;
    public final Integer A01;
    public final Integer A02;

    @NeverInline
    public ComposeMessageUserFlowEvent(C80L c80l, Integer num, Integer num2) {
        this.A01 = num;
        this.A00 = c80l;
        this.A02 = num2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A03;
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
        return "ComposeMessageUserFlowEvent";
    }
}
