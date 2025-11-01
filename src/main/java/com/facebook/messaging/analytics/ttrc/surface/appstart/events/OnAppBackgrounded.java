package com.facebook.messaging.analytics.ttrc.surface.appstart.events;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass000;

/* loaded from: classes5.dex */
public final class OnAppBackgrounded extends PRELoggingEvent {
    public static final List A00 = AbstractC76803hP.A0L();

    @NeverInline
    public OnAppBackgrounded() {
        super(AnonymousClass000.A00(287));
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnAppBackgrounded";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
