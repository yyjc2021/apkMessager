package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC165627oS;

/* loaded from: classes5.dex */
public final class CallScreenOpenThread extends PRELoggingEvent {
    public static final List A04 = AbstractC165627oS.A18();
    public int A00;
    public int A01;
    public ThreadKey A02;
    public List A03;

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "show_thread";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.perf.events.events.CallScreenOpenThread";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A04;
    }
}
