package com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class ThreadViewOnThreadClosed extends PRELoggingEvent {
    public static final List A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "threadview_on_thread_closed";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnThreadClosed";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
