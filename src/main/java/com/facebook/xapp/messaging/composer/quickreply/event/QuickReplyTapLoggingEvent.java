package com.facebook.xapp.messaging.composer.quickreply.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C9HX;

/* loaded from: classes5.dex */
public final class QuickReplyTapLoggingEvent implements ComposerEvent {
    public static final List A04 = AbstractC93754aD.A0x();
    public final C9HX A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    @NeverInline
    public QuickReplyTapLoggingEvent(C9HX c9hx, boolean z, boolean z2, boolean z3) {
        this.A00 = c9hx;
        this.A03 = z;
        this.A01 = z2;
        this.A02 = z3;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTapLoggingEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A04;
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
        return "QuickReplyTapLoggingEvent";
    }
}
