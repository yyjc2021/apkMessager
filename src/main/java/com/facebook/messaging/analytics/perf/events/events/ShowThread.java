package com.facebook.messaging.analytics.perf.events.events;

import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.EnumC141786kC;

/* loaded from: classes4.dex */
public final class ShowThread extends PRELoggingEvent {
    public static final List A05 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final ThreadViewParams A00;
    public final EnumC141786kC A01;
    public final Boolean A02;
    public final String A03;
    public final boolean A04;

    public ShowThread(ThreadViewParams threadViewParams, EnumC141786kC enumC141786kC, Boolean bool, String str, int i, boolean z) {
        super(i);
        this.A00 = threadViewParams;
        this.A01 = enumC141786kC;
        this.A03 = str;
        this.A02 = bool;
        this.A04 = z;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.perf.events.events.ShowThread";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A05;
    }
}
