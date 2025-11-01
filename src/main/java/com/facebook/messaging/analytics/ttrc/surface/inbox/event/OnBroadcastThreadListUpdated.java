package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class OnBroadcastThreadListUpdated extends PRELoggingEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final String A00;
    public final boolean A01;

    public OnBroadcastThreadListUpdated(boolean z, String str) {
        super("broadcast_thread_list_updated");
        this.A01 = z;
        this.A00 = str;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnBroadcastThreadListUpdated";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
