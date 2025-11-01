package com.facebook.xapp.messaging.threadpre.events.events.common;

import com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsQueryEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.RequestFetch;

/* loaded from: classes5.dex */
public abstract class PRELoggingEndEvent extends PRELoggingEvent {
    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return this instanceof RequestFetch ? ((RequestFetch) this).A00 : this instanceof AIBotSuggestedPromptsQueryEnd ? "/end" : "_end";
    }
}
