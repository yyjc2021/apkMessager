package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.C18M;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class OpenGroupThread extends PRELoggingEvent {
    public static final List A02 = AbstractC165627oS.A18();
    public final long A00;
    public final ThreadKey A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public OpenGroupThread(ThreadKey threadKey, long j) {
        super(C18O.A03(threadKey));
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A00 = j;
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(361);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
