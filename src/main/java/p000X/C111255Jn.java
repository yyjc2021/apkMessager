package p000X;

import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.5Jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111255Jn {
    public static final String A07 = C111255Jn.class.getName();
    public final C0NH A00;
    public final C64202vX A01;
    public final ScheduledExecutorService A02;
    public final AtomicBoolean A03;
    public final AtomicBoolean A04;
    public final InterfaceC12750aj A05;
    public volatile File A06;

    public C111255Jn(C0NH c0nh, ScheduledExecutorService scheduledExecutorService, InterfaceC12750aj interfaceC12750aj) {
        C24750yX.A0G(scheduledExecutorService, 1);
        C24750yX.A0G(c0nh, 3);
        this.A02 = scheduledExecutorService;
        this.A00 = c0nh;
        this.A05 = interfaceC12750aj;
        this.A01 = new C64202vX("TimedMicroStorage", new LinkedBlockingQueue(10), scheduledExecutorService);
        this.A04 = new AtomicBoolean(false);
        this.A03 = new AtomicBoolean(false);
    }

    public static final File A00(C111255Jn c111255Jn) {
        Object obj = c111255Jn.A06;
        if (obj == null) {
            synchronized (c111255Jn) {
                obj = c111255Jn.A06;
                if (obj == null) {
                    obj = c111255Jn.A05.get();
                    c111255Jn.A06 = (File) obj;
                }
            }
        }
        return (File) obj;
    }
}
