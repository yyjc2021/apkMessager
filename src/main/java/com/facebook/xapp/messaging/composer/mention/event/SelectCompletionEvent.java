package com.facebook.xapp.messaging.composer.mention.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.InterfaceC161597hN;

/* loaded from: classes4.dex */
public final class SelectCompletionEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public final InterfaceC161597hN A00;
    public final boolean A01;

    @NeverInline
    public SelectCompletionEvent(InterfaceC161597hN interfaceC161597hN, boolean z) {
        this.A00 = interfaceC161597hN;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.mention.event.SelectCompletionEvent";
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
        return "SelectCompletionEvent";
    }
}
