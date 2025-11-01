package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC76803hP;
import p000X.C18M;

/* loaded from: classes5.dex */
public final class MsysThreadListObserverCallbackFail extends PRELoggingEvent {
    public static final List A03 = AbstractC76803hP.A0L();
    public final String A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public MsysThreadListObserverCallbackFail(String str, String str2, String str3) {
        super(AbstractC10760Rg.A0k("query/thread_list/observer_callback/", str, "/fail"));
        this.A01 = str;
        this.A02 = str2;
        this.A00 = str3;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(1136);
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A03;
    }
}
