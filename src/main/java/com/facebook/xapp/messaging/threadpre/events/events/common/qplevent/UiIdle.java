package com.facebook.xapp.messaging.threadpre.events.events.common.qplevent;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.C18M;

/* loaded from: classes5.dex */
public final class UiIdle extends PRELoggingEvent {
    public static final List A00 = AbstractC165627oS.A18();

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "ui_idle";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(369);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
