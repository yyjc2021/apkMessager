package com.facebook.messaging.msys.thread.writewithai.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class WriteWithAiLaunchFlowEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public final WriteWithAiEntryPointEvent A00;
    public final boolean A01;
    public final boolean A02;

    @NeverInline
    public WriteWithAiLaunchFlowEvent(WriteWithAiEntryPointEvent writeWithAiEntryPointEvent, boolean z, boolean z2) {
        C24750yX.A0G(writeWithAiEntryPointEvent, 1);
        this.A00 = writeWithAiEntryPointEvent;
        this.A01 = z;
        this.A02 = z2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLaunchFlowEvent";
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
        return "WriteWithAiLaunchFlowEvent";
    }
}
