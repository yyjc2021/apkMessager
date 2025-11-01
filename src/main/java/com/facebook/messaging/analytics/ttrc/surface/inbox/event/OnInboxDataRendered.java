package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class OnInboxDataRendered extends PRELoggingEvent {
    public static final List A04 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final int A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;

    public OnInboxDataRendered(String str, boolean z, boolean z2, int i) {
        super("inbox/fragment/data_render", "_end");
        this.A02 = z;
        this.A03 = z2;
        this.A00 = i;
        this.A01 = str;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRendered";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A04;
    }
}
