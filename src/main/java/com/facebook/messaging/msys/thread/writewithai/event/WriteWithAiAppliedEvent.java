package com.facebook.messaging.msys.thread.writewithai.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C70z;

/* loaded from: classes4.dex */
public final class WriteWithAiAppliedEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public final C70z A00;
    public final String A01;
    public final boolean A02;

    @NeverInline
    public WriteWithAiAppliedEvent(C70z c70z, String str, boolean z) {
        this.A02 = z;
        this.A01 = str;
        this.A00 = c70z;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiAppliedEvent";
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
        return "WriteWithAiAppliedEvent";
    }

    public WriteWithAiAppliedEvent() {
        this(null, null, false);
    }
}
