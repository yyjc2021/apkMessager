package com.facebook.messaging.analytics.ttrc.surface.appstart.events;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.AbstractC40971qh;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class IntentHandled extends PRELoggingEvent {
    public static final List A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntentHandled(Integer num, Integer num2) {
        super(AbstractC10760Rg.A0Z("intent/", AbstractC40971qh.A00(num)));
        C24750yX.A0G(num, 1);
        C24750yX.A0G(num2, 2);
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.appstart.events.IntentHandled";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
