package com.facebook.messaging.msys.thread.writewithai.event;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C146706t0;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C70z;

/* loaded from: classes4.dex */
public final class WriteWithAiEntryPointEvent implements ActivateEvent {
    public static final List A06 = AbstractC93754aD.A0w();
    public final int A00;
    public final int A01;
    public final C70z A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    @NeverInline
    public WriteWithAiEntryPointEvent(C70z c70z, String str, String str2, int i, int i2, boolean z) {
        C24750yX.A0G(c70z, 3);
        this.A05 = z;
        this.A04 = str;
        this.A02 = c70z;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent";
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
        return "WriteWithAiEntryPointEvent";
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public /* synthetic */ boolean Bl6() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean BlA() {
        C272118f.A01(68070);
        return (C146706t0.A01(C1BN.A02(), false) && this.A05) ? false : true;
    }
}
