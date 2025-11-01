package com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;

/* loaded from: classes5.dex */
public final class IncomingCallRenderEnd extends PRELoggingEvent {
    public static final List A00 = AbstractC76803hP.A0L();

    public IncomingCallRenderEnd() {
        super("incoming_call/render", "_end");
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderEnd";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
