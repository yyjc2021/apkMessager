package com.facebook.xapp.messaging.composer.quickreply.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class QuickReplyImpressionLoggingEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public final List A00;
    public final boolean A01;
    public final boolean A02;

    @NeverInline
    public QuickReplyImpressionLoggingEvent(List list, boolean z, boolean z2) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
        this.A02 = z;
        this.A01 = z2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyImpressionLoggingEvent";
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
        return "QuickReplyImpressionLoggingEvent";
    }
}
