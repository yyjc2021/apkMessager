package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.storage.monitor.fbapps.FBAppsStorageResourceMonitor;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.2u7 */
/* loaded from: classes2.dex */
public abstract class AbstractC63482u7 implements C4G8, C4K1 {
    public final C0NH A00;
    public final LightweightQuickPerformanceLogger A01;
    public final WeakHashMap A02 = new WeakHashMap();
    public final AtomicLong A03;
    public final AtomicLong A04;
    public final C05E A05;

    public AbstractC63482u7(C0NH c0nh, C05E c05e, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, long j, boolean z) {
        this.A05 = c05e;
        this.A00 = c0nh;
        this.A01 = lightweightQuickPerformanceLogger;
        this.A04 = new AtomicLong(z ? ((System.nanoTime() / 1000000) - j) - 1000 : 0L);
        this.A03 = new AtomicLong(z ? ((System.nanoTime() / 1000000) - 14400000) - 1000 : 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x00df A[Catch: all -> 0x015d, TryCatch #9 {all -> 0x015d, blocks: (B:121:0x0020, B:125:0x0036, B:127:0x003f, B:128:0x0040, B:132:0x004b, B:134:0x0076, B:146:0x00c2, B:153:0x00db, B:187:0x015c, B:154:0x00df, B:166:0x011a, B:186:0x0159, B:184:0x0157, B:126:0x0037), top: B:214:0x0020, inners: #4 }] */
    @Override // p000X.C4K1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CcI(long j) {
        HashSet hashSetA0y;
        int i;
        long jA07;
        try {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
            lightweightQuickPerformanceLogger.markerStart(43253764);
            lightweightQuickPerformanceLogger.markerAnnotate(43253764, "available_space", j);
            WeakHashMap weakHashMap = this.A02;
            synchronized (weakHashMap) {
                try {
                    lightweightQuickPerformanceLogger.markerAnnotate(43253764, "listener_count", weakHashMap.size());
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this) {
                try {
                    C2EW c2ew = (C2EW) this;
                    if (((FBAppsStorageResourceMonitor) C273418w.A0D(c2ew.A01)).A03()) {
                        synchronized (weakHashMap) {
                            try {
                                hashSetA0y = C18N.A0y(weakHashMap.keySet());
                            } finally {
                            }
                        }
                        if (hashSetA0y.isEmpty()) {
                            i = 102;
                        } else {
                            long jNanoTime = System.nanoTime() / 1000000;
                            C0M4 c0m4 = c2ew.A00.A00;
                            if (j < C18N.A0B((InterfaceC90164Io) C273418w.A0D(((C2EX) c0m4.get()).A00), 36593125657412850L) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
                                AtomicLong atomicLong = this.A04;
                                if (jNanoTime - atomicLong.get() > C18N.A0B((InterfaceC90164Io) C273418w.A0D(((C2EX) c0m4.get()).A00), 36593125658133747L)) {
                                    lightweightQuickPerformanceLogger.markerStart(43253766);
                                    Iterator it = hashSetA0y.iterator();
                                    boolean z = true;
                                    while (it.hasNext()) {
                                        try {
                                            try {
                                                ((InterfaceC76653fj) it.next()).trimToNothing();
                                                z = false;
                                            } catch (Exception e) {
                                                this.A00.softReport("DiskTrimmableManager", e);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (!z) {
                                                s = 2;
                                            }
                                            lightweightQuickPerformanceLogger.markerEnd(43253766, s);
                                        }
                                    }
                                    lightweightQuickPerformanceLogger.markerEnd(43253766, z ? (short) 3 : (short) 2);
                                    long jNanoTime2 = System.nanoTime() / 1000000;
                                    this.A03.set(jNanoTime2);
                                    atomicLong.set(jNanoTime2);
                                    i = 1;
                                } else {
                                    AtomicLong atomicLong2 = this.A03;
                                    long j2 = jNanoTime - atomicLong2.get();
                                    c0m4.get();
                                    if (j2 > 14400000) {
                                        try {
                                            lightweightQuickPerformanceLogger.markerStart(43253765);
                                            Iterator it2 = hashSetA0y.iterator();
                                            boolean z2 = true;
                                            while (it2.hasNext()) {
                                                try {
                                                    try {
                                                        ((InterfaceC76653fj) it2.next()).trimToMinimum();
                                                        z2 = false;
                                                    } catch (Exception e2) {
                                                        this.A00.softReport("DiskTrimmableManager", e2);
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    if (!z2) {
                                                        s = 2;
                                                    }
                                                    lightweightQuickPerformanceLogger.markerEnd(43253765, s);
                                                    throw th;
                                                }
                                            }
                                            lightweightQuickPerformanceLogger.markerEnd(43253765, z2 ? (short) 3 : (short) 2);
                                            atomicLong2.set(System.nanoTime() / 1000000);
                                            i = 2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } else {
                                        i = 103;
                                    }
                                }
                            }
                        }
                    } else {
                        i = 101;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            lightweightQuickPerformanceLogger.markerAnnotate(43253764, "trim_action", i);
            short s = 2;
            if (i > 100) {
                s = 105;
                jA07 = j;
            } else {
                C05E c05e = this.A05;
                c05e.A08();
                jA07 = c05e.A07(C0RG.A00);
            }
            lightweightQuickPerformanceLogger.markerAnnotate(43253764, "available_space_change", jA07 - j);
            lightweightQuickPerformanceLogger.markerEnd(43253764, s);
        } catch (Throwable th6) {
            this.A01.markerEnd(43253764, (short) 3);
            throw th6;
        }
    }

    @Override // p000X.C4G8
    public void CmE(InterfaceC76653fj interfaceC76653fj) {
        try {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
            lightweightQuickPerformanceLogger.markerStart(43253763);
            WeakHashMap weakHashMap = this.A02;
            synchronized (weakHashMap) {
                weakHashMap.put(interfaceC76653fj, AnonymousClass001.A0K());
            }
            lightweightQuickPerformanceLogger.markerEnd(43253763, (short) 2);
        } catch (Throwable th) {
            this.A01.markerEnd(43253763, (short) 2);
            throw th;
        }
    }
}
