package com.facebook.messaging.analytics.ttrc.surface.msys.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C05A;
import p000X.C08540Fu;
import p000X.C24750yX;
import p000X.C2DB;

/* loaded from: classes2.dex */
public final class SyncGroupStatusUpdate extends PRELoggingEvent {
    public static final List A03 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final int A00;
    public final int A01;
    public final long A02;

    public SyncGroupStatusUpdate(int i, int i2, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append("sync_group/");
        sb.append(i);
        sb.append('/');
        sb.append(C2DB.A00(i2));
        String string = sb.toString();
        C24750yX.A0G(string, 1);
        C08540Fu c08540FuA0E = C05A.A0E();
        super(string, "", c08540FuA0E, c08540FuA0E, c08540FuA0E, j2);
        this.A00 = i;
        this.A01 = i2;
        this.A02 = j;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.msys.event.SyncGroupStatusUpdate";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A03;
    }
}
