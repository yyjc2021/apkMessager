package com.facebook.messaging.analytics.ttrc.surface.search.event;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C18M;

/* loaded from: classes7.dex */
public final class OnSearchItemThreadKeyResolve extends PRELoggingEvent {
    public static final List A02 = AbstractC76803hP.A0L();
    public OnSearchItemClicked A00;
    public ThreadKey A01;

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(362);
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
