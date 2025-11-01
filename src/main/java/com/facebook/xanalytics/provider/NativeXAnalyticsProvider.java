package com.facebook.xanalytics.provider;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.xanalytics.XAnalyticsHolder;
import com.facebook.xanalytics.XAnalyticsNative;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC28831Gk;
import p000X.AbstractC96434fP;
import p000X.AnonymousClass001;
import p000X.C0L4;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C35877H5p;
import p000X.InterfaceC873644t;

/* loaded from: classes4.dex */
public final class NativeXAnalyticsProvider implements InterfaceC873644t {
    public final XAnalyticsNative A03;
    public final String A04;
    public final ScheduledExecutorService A05;
    public final C0L4 A06;
    public final C0M4 A02 = C271818c.A00(114698);
    public final C0M4 A01 = C271818c.A00(65933);
    public ScheduledFuture A00 = null;

    static {
        NativeXAnalyticsProvider.class.toString();
    }

    public NativeXAnalyticsProvider() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
        C0L4 c0l4 = (C0L4) AbstractC272018e.A05(131144);
        Context contextA00 = FbInjector.A00();
        this.A06 = c0l4;
        XAnalyticsNative xAnalyticsNative = new XAnalyticsNative();
        this.A03 = xAnalyticsNative;
        String absolutePath = AbstractC28831Gk.A00(contextA00).AZT(null, 1651433207).getAbsolutePath();
        this.A04 = absolutePath;
        String strAZO = c0l4.AZO();
        String strA0k = AbstractC10760Rg.A0k(c0l4.AZO(), "|", c0l4.AZU());
        C35877H5p c35877H5p = new C35877H5p(this);
        String[] strArr = {strAZO, strA0k, absolutePath, "graph.facebook.com"};
        if ("graph.facebook.com".length() == 0) {
            strArr[3] = "graph.facebook.com";
        }
        if (scheduledExecutorService == null) {
            throw AnonymousClass001.A0L("Executor Required for xAnalytics");
        }
        xAnalyticsNative.init(strArr, c35877H5p, null, scheduledExecutorService, 97, 11, 51200);
        this.A05 = scheduledExecutorService;
        AbstractC96434fP.A00.add(NativeXAnalyticsProvider.class.getName());
    }

    @Override // p000X.InterfaceC873644t
    public /* bridge */ /* synthetic */ XAnalyticsHolder BP9() {
        return this.A03;
    }
}
