package p000X;

import android.os.Debug;
import android.util.Log;
import com.facebook.bpf.BpfCounters;
import com.facebook.common.dextricks.stats.ClassLoadingStats;
import com.facebook.common.perfcounter.PerfCounter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0dU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14370dU extends AbstractC14360dT {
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
    public ClassLoadingStats.SnapshotStats A0A;
    public Map A0B;
    public boolean A0C;

    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map A01(Map map) {
        HashMap mapA0w;
        String str = AbstractC15440fG.A00;
        if (!(!AnonymousClass001.A1O(str.length()))) {
            return null;
        }
        try {
            try {
                C06P c06p = new C06P(str);
                try {
                    mapA0w = AnonymousClass001.A0w();
                    int i = c06p.A00;
                    if (i > -1 && BpfCounters.A00) {
                        BpfCounters.getBpfCountersImpl(mapA0w, i);
                    }
                    c06p.close();
                } finally {
                }
            } catch (IOException e) {
                e = e;
                if (Log.isLoggable("FbPerfStats", 5)) {
                }
                if (mapA0w == null) {
                }
            }
        } catch (IOException e2) {
            e = e2;
            mapA0w = null;
            if (Log.isLoggable("FbPerfStats", 5)) {
                Log.w("FbPerfStats", "Failed to read Bpf counters map.", e);
            }
            if (mapA0w == null) {
            }
        }
        if (mapA0w == null) {
            return null;
        }
        if (map == null) {
            return mapA0w;
        }
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            long jA07 = AnonymousClass001.A07(entryA13.getValue());
            Number number = (Number) map.get(key);
            if (number != null) {
                AnonymousClass001.A1B(key, jA07 - number.longValue(), map);
            }
        }
        return map;
    }

    @Override // p000X.AbstractC14360dT, p000X.InterfaceC14350dS
    public void AVn() {
        if (!this.A0I || this.A0H) {
            return;
        }
        if (this.A0C) {
            A02(true);
            PerfCounter.end();
            this.A0C = false;
            this.A0B = A01(this.A0B);
        }
        ClassLoadingStats classLoadingStatsA00 = ClassLoadingStats.A00();
        ClassLoadingStats.SnapshotStats snapshotStats = this.A0A;
        if (snapshotStats == null) {
            throw AnonymousClass001.A0O();
        }
        this.A0A = new ClassLoadingStats.SnapshotStats(classLoadingStatsA00.getClassLoadsAttempted() - snapshotStats.A00, classLoadingStatsA00.getClassLoadsFailed() - snapshotStats.A01, classLoadingStatsA00.getDexFileQueries() - snapshotStats.A02, classLoadingStatsA00.getLocatorAssistedClassLoads() - snapshotStats.A04, classLoadingStatsA00.getIncorrectDfaGuesses() - snapshotStats.A03);
        C20050pB.A08.size();
        super.AVn();
    }

    public static final long A00(String str, Map map) {
        Number number = (Number) map.get(str);
        if (number != null) {
            return number.longValue();
        }
        return -1L;
    }

    private final void A02(boolean z) {
        HashMap mapA0w = AnonymousClass001.A0w();
        synchronized (PerfCounter.locK) {
            if (PerfCounter.callerCount != 0) {
                PerfCounter.nativeReport(mapA0w);
            }
        }
        long jA00 = A00("user-only-instructions", mapA0w);
        long jA002 = A00("process-user-kernel-instructions", mapA0w);
        long jA003 = A00("process-user-only-instructions", mapA0w);
        long jA004 = A00("main-th-user-kernel-instructions", mapA0w);
        long jA005 = A00("main-th-user-only-instructions", mapA0w);
        long jA006 = A00("user-kernel-instructions", mapA0w);
        long jA007 = A00("perf_cpu_clock", mapA0w);
        long jA008 = A00("perf_task_clock", mapA0w);
        long j = -1;
        if (z) {
            long j2 = this.A04;
            jA00 = (j2 == -1 || jA00 == -1) ? -1L : jA00 - j2;
            long j3 = this.A07;
            jA002 = (j3 == -1 || jA002 == -1) ? -1L : jA002 - j3;
            long j4 = this.A06;
            jA003 = (j4 == -1 || jA003 == -1) ? -1L : jA003 - j4;
            long j5 = this.A09;
            jA004 = (j5 == -1 || jA004 == -1) ? -1L : jA004 - j5;
            long j6 = this.A05;
            jA005 = (j6 == -1 || jA005 == -1) ? -1L : jA005 - j6;
            long j7 = this.A08;
            jA006 = (j7 == -1 || jA006 == -1) ? -1L : jA006 - j7;
            long j8 = this.A02;
            jA007 = (j8 == -1 || jA007 == -1) ? -1L : jA007 - j8;
            long j9 = this.A03;
            if (j9 != -1 && jA008 != -1) {
                j = jA008 - j9;
            }
        } else {
            j = jA008;
        }
        this.A04 = jA00;
        this.A07 = jA002;
        this.A06 = jA003;
        this.A09 = jA004;
        this.A05 = jA005;
        this.A08 = jA006;
        this.A02 = jA007;
        this.A03 = j;
    }

    @Override // p000X.AbstractC14360dT
    public void A03() {
        super.A03();
        this.A0A = null;
        this.A0B = null;
        this.A04 = -1L;
        this.A07 = -1L;
        this.A06 = -1L;
        this.A09 = -1L;
        this.A05 = -1L;
        this.A08 = -1L;
        this.A02 = -1L;
        this.A03 = -1L;
        this.A0C = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: UnsatisfiedLinkError -> 0x005a, all -> 0x0063, TRY_LEAVE, TryCatch #2 {UnsatisfiedLinkError -> 0x005a, blocks: (B:22:0x0051, B:24:0x0057), top: B:35:0x0051, outer: #1 }] */
    @Override // p000X.AbstractC14360dT, p000X.InterfaceC14350dS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AVm() {
        super.AVm();
        this.A0A = ClassLoadingStats.A00().A01();
        if (C17950lL.A01() && !this.A0C) {
            if (PerfCounter.isEnabled()) {
                synchronized (PerfCounter.locK) {
                    int i = PerfCounter.callerCount;
                    if (i > 0) {
                        PerfCounter.callerCount = i + 1;
                    } else if (!PerfCounter.libLoaded) {
                        try {
                            try {
                                C17950lL.loadLibrary("perfcounter");
                                PerfCounter.libLoaded = true;
                                try {
                                    if (PerfCounter.nativeBegin()) {
                                        PerfCounter.callerCount = 1;
                                    }
                                } catch (UnsatisfiedLinkError e) {
                                    Log.e("PerfCounter", "Cannot find PerfCounter.nativeBegin()", e);
                                }
                            } catch (UnsatisfiedLinkError e2) {
                                Log.e("PerfCounter", "Cannot find native library for PerfCounter", e2);
                            } catch (Error e3) {
                                Log.e("PerfCounter", "Cannot Initialize PerfCounter due to unknown error", e3);
                            }
                        } catch (Exception e4) {
                            Log.e("PerfCounter", "Cannot Initialize PerfCounter due to unknown error", e4);
                        }
                    } else if (PerfCounter.nativeBegin()) {
                    }
                }
            }
            A02(false);
            this.A0C = true;
            this.A0B = A01(null);
        }
        this.A01 = Debug.getNativeHeapAllocatedSize();
        Runtime runtime = Runtime.getRuntime();
        this.A00 = runtime.totalMemory() - runtime.freeMemory();
        C20050pB.A08.size();
    }
}
