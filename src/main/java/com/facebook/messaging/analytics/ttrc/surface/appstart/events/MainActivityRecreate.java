package com.facebook.messaging.analytics.ttrc.surface.appstart.events;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class MainActivityRecreate extends PRELoggingEvent {
    public static final List A04 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public MainActivityRecreate(boolean z, boolean z2, boolean z3, boolean z4) {
        super("MainActivity/recreate");
        this.A02 = z;
        this.A01 = z2;
        this.A00 = z3;
        this.A03 = z4;
    }
}
