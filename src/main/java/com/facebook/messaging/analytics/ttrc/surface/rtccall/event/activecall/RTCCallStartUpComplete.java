package com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class RTCCallStartUpComplete extends PRELoggingEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final String A00;

    @NeverInline
    public RTCCallStartUpComplete(String str) {
        super("rtc_call/start_up_complete");
        this.A00 = str;
    }
}
