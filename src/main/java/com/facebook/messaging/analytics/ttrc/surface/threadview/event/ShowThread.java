package com.facebook.messaging.analytics.ttrc.surface.threadview.event;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class ShowThread extends PRELoggingEvent {
    public static final List A03 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final ThreadKey A00;
    public final String A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowThread(ThreadKey threadKey, String str, boolean z) {
        super("nav/thread");
        C24750yX.A0G(str, 2);
        this.A00 = threadKey;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.threadview.event.ShowThread";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A03;
    }
}
