package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4zn */
/* loaded from: classes4.dex */
public final class C106724zn {
    public C106734zo A00;
    public Set A01;
    public ScheduledExecutorService A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;
    public InterfaceC12750aj A05;

    public void A00(final int i, final Object obj) {
        C106734zo c106734zo = this.A00;
        if (c106734zo == null) {
            c106734zo = (C106734zo) this.A04.get();
            this.A00 = c106734zo;
        }
        ((C106704zl) c106734zo.A00.A00).A04.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312720127301185L)) {
            ScheduledExecutorService scheduledExecutorService = this.A02;
            if (scheduledExecutorService == null) {
                scheduledExecutorService = (ScheduledExecutorService) this.A05.get();
                this.A02 = scheduledExecutorService;
            }
            scheduledExecutorService.schedule(new Runnable() { // from class: X.4zp
                public static final String __redex_internal_original_name = "MemoryMetricsManager$1";

                /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
                /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
                /* JADX WARN: Removed duplicated region for block: B:86:0x0044 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:99:0x0022 A[SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    int i2;
                    ScheduledExecutorService scheduledExecutorService2;
                    ScheduledFuture<?> scheduledFutureScheduleAtFixedRate;
                    C106724zn c106724zn = this.A01;
                    if (c106724zn.A01 == null) {
                        synchronized (c106724zn) {
                            if (c106724zn.A01 == null) {
                                c106724zn.A01 = (Set) c106724zn.A03.get();
                            }
                        }
                    }
                    for (C50W c50w : c106724zn.A01) {
                        int i3 = i;
                        Object obj2 = obj;
                        boolean z = c50w instanceof C50Y;
                        if (!z) {
                            boolean z2 = c50w instanceof C50Z;
                            boolean zBY3 = c50w.A03.BY3();
                            if (z2) {
                                if (zBY3 && i3 == 4) {
                                    scheduledExecutorService2 = c106724zn.A02;
                                    if (scheduledExecutorService2 == null) {
                                    }
                                    if (z) {
                                    }
                                }
                            } else if (!zBY3) {
                                continue;
                            } else if (i3 != 1) {
                                i2 = 2;
                                if (i3 != i2) {
                                }
                            } else {
                                scheduledExecutorService2 = c106724zn.A02;
                                if (scheduledExecutorService2 == null) {
                                }
                                if (z) {
                                }
                            }
                        } else if (!c50w.A03.BY3()) {
                            continue;
                        } else if (i3 != 5) {
                            i2 = 6;
                            if (i3 != i2) {
                                scheduledExecutorService2 = c106724zn.A02;
                                if (scheduledExecutorService2 == null) {
                                    scheduledExecutorService2 = (ScheduledExecutorService) c106724zn.A05.get();
                                    c106724zn.A02 = scheduledExecutorService2;
                                }
                                if (z) {
                                    boolean z3 = c50w instanceof C50Z;
                                    synchronized (c50w) {
                                        if (!z3) {
                                            c50w.A01(i3);
                                        } else if (obj2 != null) {
                                            C3AI c3ai = (C3AI) obj2;
                                            InterfaceC161357gz interfaceC161357gz = c50w.A01;
                                            C50T c50t = (C50T) interfaceC161357gz;
                                            c50t.A01 = C1MV.A02(c50t.A00, C0RG.A00, null, "mobile_memory_metrics", false);
                                            C50T c50t2 = (C50T) interfaceC161357gz;
                                            if (c50t2.A01.A0F()) {
                                                c50w.A02.Cr2(c50w.A00.B0N(), interfaceC161357gz);
                                                c50t2.A01.A0B(TraceFieldType.IsForeground, Boolean.valueOf(!AbstractC93734aB.A0O(c50w.A05.A00.A03).A0I()));
                                                c50t2.A01.A0D("memory_event_type", AbstractC1069950s.A00(i3));
                                                c50t2.A01.A0D("nav_destination", c3ai.A00);
                                                c50t2.A01.A0D("session_id", c50w.A00());
                                                c50t2.A01.A09();
                                            }
                                        }
                                    }
                                } else {
                                    C50Y c50y = (C50Y) c50w;
                                    synchronized (c50w) {
                                        if (i3 != 5) {
                                            if (i3 == 6) {
                                                ScheduledFuture scheduledFuture = c50y.A00;
                                                if (scheduledFuture != null) {
                                                    scheduledFuture.cancel(true);
                                                    scheduledFutureScheduleAtFixedRate = null;
                                                    c50y.A00 = scheduledFutureScheduleAtFixedRate;
                                                }
                                            }
                                        } else if (obj2 != null) {
                                            C106784zt c106784zt = (C106784zt) obj2;
                                            ScheduledFuture scheduledFuture2 = c50y.A00;
                                            if (scheduledFuture2 != null) {
                                                scheduledFuture2.cancel(true);
                                                c50y.A00 = null;
                                            }
                                            scheduledFutureScheduleAtFixedRate = scheduledExecutorService2.scheduleAtFixedRate(new RunnableC50059OAx(c50y, c106784zt.A03), c106784zt.A00, c106784zt.A01, c106784zt.A02);
                                            c50y.A00 = scheduledFutureScheduleAtFixedRate;
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        } else {
                            scheduledExecutorService2 = c106724zn.A02;
                            if (scheduledExecutorService2 == null) {
                            }
                            if (z) {
                            }
                        }
                    }
                }
            }, 0L, TimeUnit.SECONDS);
        }
    }
}
