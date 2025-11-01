package com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC76803hP;

/* loaded from: classes5.dex */
public final class ActiveCallFragmentViewCreatedStart extends PRELoggingEvent {
    public static final List A00 = AbstractC76803hP.A0L();

    @NeverInline
    public ActiveCallFragmentViewCreatedStart() {
        super("active_call/fragment/view_created", "_start");
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentViewCreatedStart";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
