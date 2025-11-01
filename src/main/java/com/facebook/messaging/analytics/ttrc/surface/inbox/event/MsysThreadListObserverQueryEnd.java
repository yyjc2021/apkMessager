package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.C05A;
import p000X.C08540Fu;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class MsysThreadListObserverQueryEnd extends PRELoggingEvent {
    public static final List A03 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final String A00;
    public final String A01;
    public final boolean A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public MsysThreadListObserverQueryEnd(String str, long j, String str2, boolean z) {
        String strA0Z = AbstractC10760Rg.A0Z("query/thread_list/observer_query/", str);
        C24750yX.A0G(strA0Z, 1);
        C08540Fu c08540FuA0E = C05A.A0E();
        super(strA0Z, "_end", c08540FuA0E, c08540FuA0E, c08540FuA0E, j);
        this.A01 = str;
        this.A00 = str2;
        this.A02 = z;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryEnd";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A03;
    }
}
