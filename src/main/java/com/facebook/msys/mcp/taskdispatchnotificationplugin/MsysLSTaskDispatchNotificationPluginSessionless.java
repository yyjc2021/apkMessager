package com.facebook.msys.mcp.taskdispatchnotificationplugin;

import java.util.Collections;
import java.util.Set;
import p000X.C24750yX;
import p000X.C77243iJ;

/* loaded from: classes3.dex */
public final class MsysLSTaskDispatchNotificationPluginSessionless extends Sessionless {
    public static final C77243iJ Companion = new C77243iJ();
    public static final String TRQ_LABEL = "145";
    public final Set allowedTaskLabels;

    public MsysLSTaskDispatchNotificationPluginSessionless() {
        Set setSingleton = Collections.singleton(TRQ_LABEL);
        C24750yX.A0C(setSingleton);
        this.allowedTaskLabels = setSingleton;
    }

    @Override // com.facebook.msys.mcp.taskdispatchnotificationplugin.Sessionless
    /* renamed from: MsysLSTaskDispatchNotificationImpl_GetAllowedTaskLabelsForNotification */
    public Set mo302x8cdf1890() {
        return this.allowedTaskLabels;
    }
}
