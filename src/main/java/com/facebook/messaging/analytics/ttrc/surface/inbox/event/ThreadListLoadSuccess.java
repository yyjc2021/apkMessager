package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class ThreadListLoadSuccess extends PRELoggingEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final String A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadListLoadSuccess(String str, String str2) {
        super("thread_list_load_success");
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = str2;
    }
}
