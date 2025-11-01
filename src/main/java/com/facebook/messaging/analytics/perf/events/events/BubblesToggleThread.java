package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class BubblesToggleThread extends PRELoggingEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public ThreadKey A00;
    public String A01;

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "bubbles_toggle_thread";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.perf.events.events.BubblesToggleThread";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
