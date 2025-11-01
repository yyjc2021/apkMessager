package com.facebook.messaging.analytics.ttrc.surface.maa.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C18M;

/* loaded from: classes8.dex */
public final class LaunchCAAStartupScreen extends PRELoggingEvent {
    public static final List A00 = AbstractC76803hP.A0L();

    public LaunchCAAStartupScreen() {
        super("launch_caa_startup_screen");
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(1140);
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
