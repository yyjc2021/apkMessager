package com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C5VO;

/* loaded from: classes8.dex */
public final class OnMediaViewFragmentViewCreated extends PRELoggingEvent {
    public static final List A02 = AbstractC76803hP.A0L();
    public C5VO A00;
    public String A01;

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewFragmentViewCreated";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
