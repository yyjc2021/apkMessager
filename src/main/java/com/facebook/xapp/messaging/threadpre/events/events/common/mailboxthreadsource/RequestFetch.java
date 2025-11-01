package com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEndEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes5.dex */
public final class RequestFetch extends PRELoggingEndEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEndEvent", "com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final String A00;

    public RequestFetch(int i, String str, String str2) {
        super(i);
        StringBuilder sb = new StringBuilder();
        sb.append('/');
        sb.append(str2);
        sb.append('/');
        sb.append(str);
        this.A00 = sb.toString();
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "data/request_fetch";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.RequestFetch";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
