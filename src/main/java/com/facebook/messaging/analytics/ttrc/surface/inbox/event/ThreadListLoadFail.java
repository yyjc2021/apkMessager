package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C18M;

/* loaded from: classes3.dex */
public final class ThreadListLoadFail extends PRELoggingEvent {
    public static final List A04 = AbstractC76803hP.A0L();
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(1139);
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A04;
    }
}
