package com.facebook.messaging.analytics.ttrc.surface.appstart.events;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class ActivityResume extends PRELoggingEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public static final ActivityResume A00 = new ActivityResume(AbstractC10760Rg.A0Z("", "/activity/resume"));

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityResume";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
