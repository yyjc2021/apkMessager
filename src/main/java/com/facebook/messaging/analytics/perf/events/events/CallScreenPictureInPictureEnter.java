package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC165627oS;

/* loaded from: classes5.dex */
public final class CallScreenPictureInPictureEnter extends PRELoggingEvent {
    public static final List A02 = AbstractC165627oS.A18();
    public final boolean A00;
    public final ThreadKey A01;

    public CallScreenPictureInPictureEnter(ThreadKey threadKey, int i, boolean z) {
        super(i);
        this.A01 = threadKey;
        this.A00 = z;
    }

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
        return "com.facebook.messaging.analytics.perf.events.events.CallScreenPictureInPictureEnter";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
