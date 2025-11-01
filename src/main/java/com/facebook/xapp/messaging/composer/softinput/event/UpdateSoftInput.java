package com.facebook.xapp.messaging.composer.softinput.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class UpdateSoftInput implements ComposerEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final int A00;
    public final boolean A01;

    @NeverInline
    public UpdateSoftInput(boolean z, int i) {
        this.A01 = z;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput";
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
    public boolean BAe() {
        return true;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "UpdateSoftInput";
    }
}
