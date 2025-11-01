package p000X;

import android.os.Debug;
import com.facebook.profilo.logger.MultiBufferLogger;

/* renamed from: X.0Gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08750Gv {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public final MultiBufferLogger A0A;

    private void A00(long j, long j2, int i) {
        if (j > j2) {
            this.A0A.writeStandardEntry(6, 44, 0L, 0, i, 0, j);
        }
    }

    private void A01(long j, long j2, int i) {
        if (j != j2) {
            this.A0A.writeStandardEntry(6, 44, 0L, 0, i, 0, j);
        }
    }

    public C08750Gv(MultiBufferLogger multiBufferLogger) {
        this.A0A = multiBufferLogger;
    }

    public void A02() throws NumberFormatException {
        long globalAllocCount = Debug.getGlobalAllocCount();
        A00(globalAllocCount, this.A00, 9240593);
        this.A00 = globalAllocCount;
        long globalAllocSize = Debug.getGlobalAllocSize();
        A00(globalAllocSize, this.A01, 9240594);
        this.A01 = globalAllocSize;
        String runtimeStat = Debug.getRuntimeStat("art.gc.gc-count");
        if (runtimeStat != null) {
            long j = Long.parseLong(runtimeStat);
            A00(j, this.A04, 9240595);
            this.A04 = j;
        }
        String runtimeStat2 = Debug.getRuntimeStat("art.gc.gc-time");
        if (runtimeStat2 != null) {
            long j2 = Long.parseLong(runtimeStat2);
            A00(j2, this.A05, 9240665);
            this.A05 = j2;
        }
        String runtimeStat3 = Debug.getRuntimeStat("art.gc.blocking-gc-count");
        if (runtimeStat3 != null) {
            long j3 = Long.parseLong(runtimeStat3);
            A00(j3, this.A02, 9240664);
            this.A02 = j3;
        }
        String runtimeStat4 = Debug.getRuntimeStat("art.gc.blocking-gc-time");
        if (runtimeStat4 != null) {
            long j4 = Long.parseLong(runtimeStat4);
            A00(j4, this.A03, 9240666);
            this.A03 = j4;
        }
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        long j5 = runtime.totalMemory();
        long jFreeMemory = j5 - runtime.freeMemory();
        long j6 = jMaxMemory - jFreeMemory;
        A01(jFreeMemory, this.A09, 9240636);
        A01(j6, this.A06, 9240634);
        A01(jMaxMemory, this.A07, 9240635);
        A01(j5, this.A08, 9240637);
        this.A07 = jMaxMemory;
        this.A08 = j5;
        this.A09 = jFreeMemory;
        this.A06 = j6;
    }
}
