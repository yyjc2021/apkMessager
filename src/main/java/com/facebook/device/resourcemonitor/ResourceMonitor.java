package com.facebook.device.resourcemonitor;

import com.facebook.device.resourcemonitor.ResourceMonitor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C34689Gdh;
import p000X.InterfaceC162027i4;

/* loaded from: classes4.dex */
public final class ResourceMonitor {
    public ScheduledFuture A00;
    public boolean A01;
    public boolean A02;
    public final C0M4 A04 = C271818c.A00(16429);
    public final Runnable A05 = new Runnable() { // from class: X.4gD
        public static final String __redex_internal_original_name = "ResourceMonitor$1";

        @Override // java.lang.Runnable
        public void run() {
            try {
                throw AnonymousClass001.A0R("updateMemoryUsage");
            } catch (Exception e) {
                C18960nH.A05(ResourceMonitor.class, "updateMemoryUsage throws", e);
            }
        }
    };
    public final InterfaceC162027i4 A03 = new C34689Gdh(this, 1);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 com.facebook.device.resourcemonitor.ResourceMonitor) */
    public static synchronized void A00(ResourceMonitor resourceMonitor) {
        synchronized (resourceMonitor) {
            if (resourceMonitor.A02 && resourceMonitor.A01 && resourceMonitor.A00 == null) {
                resourceMonitor.A00 = ((ScheduledExecutorService) resourceMonitor.A04.get()).scheduleAtFixedRate(resourceMonitor.A05, 0L, 3000L, TimeUnit.MILLISECONDS);
            }
        }
    }
}
