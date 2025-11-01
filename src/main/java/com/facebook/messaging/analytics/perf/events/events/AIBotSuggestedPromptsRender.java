package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.AbstractC93724aA;
import p000X.C18M;

/* loaded from: classes6.dex */
public final class AIBotSuggestedPromptsRender extends PRELoggingEvent {
    public static final List A02 = AbstractC165627oS.A18();
    public int A00;
    public ThreadKey A01;

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return AbstractC93724aA.A00(1623);
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(358);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
