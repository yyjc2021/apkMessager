package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEndEvent;
import java.util.List;
import p000X.AbstractC165617oR;
import p000X.C18M;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class AIBotSuggestedPromptsQueryEnd extends PRELoggingEndEvent {
    public static final List A01 = AbstractC165617oR.A0y("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEndEvent", "com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final ThreadKey A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIBotSuggestedPromptsQueryEnd(ThreadKey threadKey) {
        super(C18O.A03(threadKey));
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "suggested_prompts/query";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(356);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
