package com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl.MessengerE2EEMessageReminderProcessorImplementation$processNotification$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes7.dex */
public final class C0168x2c063126 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0168x2c063126(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H("MessengerE2EEMessageReminderProcessorImplementation", "Uncaught exception when updating nux state", th);
    }
}
