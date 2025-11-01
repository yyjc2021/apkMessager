package com.facebook.xapp.messaging.composer.quickreply.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.EBF;

/* loaded from: classes5.dex */
public final class QuickReplyLoggingEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public final EBF A00;
    public final String A01;

    @NeverInline
    public QuickReplyLoggingEvent(EBF ebf, String str) {
        this.A00 = ebf;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyLoggingEvent";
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
        return "QuickReplyLoggingEvent";
    }
}
