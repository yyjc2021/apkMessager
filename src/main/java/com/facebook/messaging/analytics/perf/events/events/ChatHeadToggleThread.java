package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C18M;

/* loaded from: classes11.dex */
public final class ChatHeadToggleThread extends PRELoggingEvent {
    public static final List A03 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public String A00;
    public String A01;
    public boolean A02;

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "chat_head_toggle_thread";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(359);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A03;
    }
}
