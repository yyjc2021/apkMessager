package com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class ThreadViewOnResumeStart extends PRELoggingStartEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent", "com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final ThreadKey A00;

    public ThreadViewOnResumeStart(ThreadKey threadKey, int i) {
        super(i);
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
