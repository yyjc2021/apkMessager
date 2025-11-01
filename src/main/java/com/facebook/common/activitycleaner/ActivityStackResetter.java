package com.facebook.common.activitycleaner;

import java.lang.ref.WeakReference;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC96434fP;
import p000X.C0M4;
import p000X.C271818c;

/* loaded from: classes2.dex */
public final class ActivityStackResetter {
    public WeakReference A00;
    public final C0M4 A02 = C271818c.A00(16399);
    public final C0M4 A01 = C271818c.A00(16698);
    public final C0M4 A03 = C271818c.A00(65750);
    public final AtomicReference A04 = new AtomicReference(null);

    public static void A00(ActivityStackResetter activityStackResetter) {
        Future future = (Future) activityStackResetter.A04.getAndSet(null);
        if (future != null) {
            future.cancel(true);
        }
        AbstractC96434fP.A00.remove(ActivityStackResetter.class.getName());
        activityStackResetter.A00 = null;
    }
}
