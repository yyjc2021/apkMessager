package com.facebook.xapp.messaging.composer.quickreply.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C24750yX;
import p000X.C9YZ;

/* loaded from: classes5.dex */
public final class QuickReplyMenuSelectedEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public final C9YZ A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public QuickReplyMenuSelectedEvent(C9YZ c9yz, String str, String str2) {
        C24750yX.A0G(c9yz, 1);
        this.A00 = c9yz;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyMenuSelectedEvent";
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
        return "QuickReplyMenuSelectedEvent";
    }
}
