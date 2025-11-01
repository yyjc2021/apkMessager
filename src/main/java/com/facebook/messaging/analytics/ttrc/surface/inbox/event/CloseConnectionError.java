package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C70033Iv;

/* loaded from: classes3.dex */
public final class CloseConnectionError extends PRELoggingEvent {
    public static final C70033Iv A01 = new C70033Iv();
    public static final List A02 = AbstractC76803hP.A0L();
    public Exception A00;

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionError";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
