package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent;
import java.util.List;
import p000X.AbstractC165617oR;
import p000X.C18M;

/* loaded from: classes5.dex */
public final class AIBotNuxCreateViewStart extends PRELoggingStartEvent {
    public static final List A00 = AbstractC165617oR.A0y("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent", "com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "ai_bot_nux_create_view";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(354);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
