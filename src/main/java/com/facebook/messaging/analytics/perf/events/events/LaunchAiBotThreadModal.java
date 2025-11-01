package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.C18M;

/* loaded from: classes6.dex */
public final class LaunchAiBotThreadModal extends PRELoggingEvent {
    public static final List A02 = AbstractC165627oS.A18();
    public ThreadKey A00;
    public String A01;

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "launch_ai_bot_thread_modal";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
