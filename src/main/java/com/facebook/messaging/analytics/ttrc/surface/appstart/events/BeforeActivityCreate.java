package com.facebook.messaging.analytics.ttrc.surface.appstart.events;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class BeforeActivityCreate extends PRELoggingEvent {
    public static final List A07 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final long A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeforeActivityCreate(Integer num, String str, String str2, String str3, String str4, boolean z) {
        super(AbstractC10760Rg.A0Z(str, "/activity/create"));
        C24750yX.A0G(num, 3);
        this.A02 = str;
        this.A05 = str2;
        this.A01 = num;
        this.A06 = z;
        this.A04 = str3;
        this.A03 = str4;
        this.A00 = System.currentTimeMillis();
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.appstart.events.BeforeActivityCreate";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A07;
    }
}
