package com.facebook.xapp.messaging.composer.quickreply.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C9HX;

/* loaded from: classes5.dex */
public final class QuickReplySendEvent implements ComposerEvent {
    public static final List A06 = AbstractC93754aD.A0x();
    public C9HX A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.quickreply.event.QuickReplySendEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A06;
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
        return "QuickReplySendEvent";
    }
}
