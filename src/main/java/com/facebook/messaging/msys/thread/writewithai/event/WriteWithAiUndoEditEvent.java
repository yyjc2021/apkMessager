package com.facebook.messaging.msys.thread.writewithai.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class WriteWithAiUndoEditEvent implements ComposerEvent {
    public static final WriteWithAiUndoEditEvent A00 = new WriteWithAiUndoEditEvent();
    public static final List A01 = AbstractC93754aD.A0x();

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiUndoEditEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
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
        return "WriteWithAiUndoEditEvent";
    }
}
