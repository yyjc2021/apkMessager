package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class MsysThreadListObserverCallbackEnd extends PRELoggingEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final String A00;
    public final String A01;

    public MsysThreadListObserverCallbackEnd(String str, String str2) {
        super(AbstractC10760Rg.A0Z("query/thread_list/observer_callback/", str), "_end");
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackEnd";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
