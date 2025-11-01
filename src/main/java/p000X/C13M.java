package p000X;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.13M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C13M {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C254611i A01;
    public final /* synthetic */ C257612m A02;
    public final /* synthetic */ C13P A03;
    public final /* synthetic */ C13Z A04;
    public final /* synthetic */ AbstractC260313n A05;
    public final /* synthetic */ ExecutorService A06;
    public final /* synthetic */ ScheduledExecutorService A07;
    public final /* synthetic */ boolean A08;

    public C13M(Context context, C254611i c254611i, C257612m c257612m, C13P c13p, C13Z c13z, AbstractC260313n abstractC260313n, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this.A03 = c13p;
        this.A04 = c13z;
        this.A08 = z;
        this.A02 = c257612m;
        this.A07 = scheduledExecutorService;
        this.A05 = abstractC260313n;
        this.A00 = context;
        this.A01 = c254611i;
        this.A06 = executorService;
    }
}
