package com.facebook.messaging.analytics.ttrc.surface.connectivity.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC41901sV;
import p000X.C24750yX;
import p000X.EnumC41891sT;

/* loaded from: classes2.dex */
public final class ConnectionStateUpdate extends PRELoggingEvent {
    public static final List A03 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final long A00;
    public final EnumC41891sT A01;
    public final Integer A02;

    public ConnectionStateUpdate(EnumC41891sT enumC41891sT, Integer num) {
        C24750yX.A0G(num, 2);
        StringBuilder sb = new StringBuilder();
        sb.append("conn/");
        sb.append(enumC41891sT);
        sb.append('/');
        sb.append(AbstractC41901sV.A00(num));
        super(sb.toString());
        this.A01 = enumC41891sT;
        this.A02 = num;
        this.A00 = System.currentTimeMillis();
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.connectivity.event.ConnectionStateUpdate";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A03;
    }
}
