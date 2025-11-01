package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.memorytimeline.MemoryTimeline;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5PT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5PT implements InterfaceC24070ws {
    public final long A00;
    public final long A01;
    public final C80613od A02;
    public final ScheduledExecutorService A03;
    public volatile boolean A04;

    public C5PT(C80613od c80613od, ScheduledExecutorService scheduledExecutorService, long j, long j2, long j3, long j4) {
        Random random = new Random();
        if (j2 > 0) {
            if (((int) ((j2 - j) + 1)) > 0) {
                this.A00 = j + random.nextInt(r13);
            } else {
                C18960nH.A0O("MemoryDumpTimelineSubscriber", "Invalid java heap limit range for dumping: %d, %d", AbstractC93754aD.A1a(j, j2));
            }
        }
        if (j4 > 0) {
            if (((int) ((j4 - j3) + 1)) > 0) {
                this.A01 = j3 + random.nextInt(r7);
            } else {
                C18960nH.A0O("MemoryDumpTimelineSubscriber", "Invalid resident anonymous limit range for dumping: %d, %d", AbstractC93754aD.A1a(j3, j4));
            }
        }
        this.A02 = c80613od;
        this.A03 = scheduledExecutorService;
        long jA01 = c80613od.A01();
        if (jA01 <= 0) {
            this.A04 = true;
        } else {
            this.A04 = false;
            scheduledExecutorService.schedule(new Runnable() { // from class: X.TtC
                public static final String __redex_internal_original_name = "MemoryDumpTimelineSubscriber$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A04 = true;
                }
            }, jA01, TimeUnit.MILLISECONDS);
        }
    }

    @Override // p000X.InterfaceC24070ws
    public int BAU() {
        int i = this.A00 > 0 ? 1 : 0;
        return this.A01 > 0 ? i | 1024 : i;
    }

    @Override // p000X.InterfaceC24070ws
    public void C3b(C0QZ c0qz) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC24070ws
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CHT(MemoryTimeline memoryTimeline, C10470Pv c10470Pv) {
        StringBuilder sbA0k;
        String string;
        for (C10460Pt c10460Pt : c10470Pv.A00) {
            C0G0 c0g0 = c10460Pt.A02;
            if (c0g0 == C0G0.A0F) {
                long j = this.A01;
                if (j > 0) {
                    long j2 = c10460Pt.A00 / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                    if (j2 > j) {
                        sbA0k = AnonymousClass001.A0k();
                        AbstractC93744aC.A1Q("Resident anonymous size of ", " bigger than ", sbA0k, j2);
                        sbA0k.append(j);
                        string = sbA0k.toString();
                        if (string == null) {
                            C80613od c80613od = this.A02;
                            long jA01 = c80613od.A01();
                            this.A04 = false;
                            if (jA01 <= 0) {
                                C80473oP.A00().A02().A06("Daily", string, 0);
                                jA01 = c80613od.A00();
                            }
                            this.A03.schedule(new Runnable() { // from class: X.TtB
                                public static final String __redex_internal_original_name = "MemoryDumpTimelineSubscriber$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.A00.A04 = true;
                                }
                            }, jA01, TimeUnit.MILLISECONDS);
                            return;
                        }
                        return;
                    }
                }
            }
            if (c0g0 == C0G0.A0X) {
                long j3 = this.A00;
                if (j3 > 0) {
                    long j4 = c10460Pt.A00 / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                    if (j4 > j3) {
                        sbA0k = AnonymousClass001.A0k();
                        AbstractC93744aC.A1Q("Java heap size of ", " bigger than ", sbA0k, j4);
                        sbA0k.append(j3);
                        string = sbA0k.toString();
                        if (string == null) {
                        }
                    }
                } else {
                    continue;
                }
            } else {
                continue;
            }
        }
    }

    @Override // p000X.InterfaceC24070ws
    public boolean DLO() {
        return this.A04;
    }
}
