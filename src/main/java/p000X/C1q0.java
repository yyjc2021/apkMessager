package p000X;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.1q0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1q0 {
    public long A00;
    public ScheduledFuture A01;
    public final C0Js A02;
    public final C4AF A03;
    public final ScheduledExecutorService A04;
    public final Context A05;

    public C1q0(Context context, C4AF c4af, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(scheduledExecutorService, 4);
        this.A05 = context;
        this.A03 = c4af;
        this.A04 = scheduledExecutorService;
        this.A02 = (C0Js) C272118f.A01(65750);
    }
}
