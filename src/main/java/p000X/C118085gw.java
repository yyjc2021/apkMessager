package p000X;

import android.os.SystemClock;
import android.util.Log;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118085gw {
    public static final C118085gw A06 = new C118085gw();
    public C7B1 A01;
    public Boolean A02;
    public volatile Map A05 = new HashMap();
    public final C118095gx A03 = new C118095gx(this);
    public int A00 = 0;
    public volatile long A04 = -1;

    public static boolean A00(C118085gw c118085gw, C6K7 c6k7, boolean z) {
        if (!c6k7.A0E || c118085gw.A04 == -1 || SystemClock.elapsedRealtime() - c118085gw.A04 <= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
            return z ? c6k7.A0M : c6k7.A0L;
        }
        return false;
    }

    public InterfaceC165207nX A01(C7B1 c7b1, C6K7 c6k7, Integer num, String str, boolean z) throws C52306PkL {
        Set set;
        if (this.A01 == null) {
            this.A01 = c7b1;
        }
        if (this.A02 == null) {
            synchronized (this) {
                if (this.A02 == null) {
                    boolean z2 = c6k7.A0R;
                    this.A02 = Boolean.valueOf(z2);
                    if (z2) {
                        this.A05 = new ConcurrentHashMap();
                    }
                }
            }
        }
        if (!c6k7.A0J) {
            if (A00(this, c6k7, z) && (!str.equals("meta.dav1d.av1.decoder") || !c6k7.A0C)) {
                synchronized (this) {
                    Set set2 = (Set) this.A05.get(str);
                    if (set2 != null && !set2.isEmpty()) {
                        this.A00--;
                        Iterator it = set2.iterator();
                        InterfaceC165207nX interfaceC165207nX = (InterfaceC165207nX) it.next();
                        it.remove();
                        C7B1 c7b12 = this.A01;
                        if (c7b12 == null) {
                            c7b12 = C154937Lh.A00;
                        }
                        c7b12.A04(num, str, interfaceC165207nX.hashCode(), z);
                        return interfaceC165207nX;
                    }
                }
            }
            try {
                C7B1 c7b13 = this.A01;
                if (c7b13 == null) {
                    c7b13 = C154937Lh.A00;
                }
                C6PL c6plA00 = c7b13.A00(num, str, z);
                InterfaceC165207nX interfaceC165207nXA00 = C118095gx.A00(str, z);
                C7B1 c7b14 = this.A01;
                if (c7b14 == null) {
                    c7b14 = C154937Lh.A00;
                }
                c7b14.A03(c6plA00, interfaceC165207nXA00.hashCode());
                return interfaceC165207nXA00;
            } catch (Exception e) {
                throw new C52306PkL(str, e);
            }
        }
        C118085gw c118085gw = this.A03.A02;
        if (A00(c118085gw, c6k7, z) && (!str.equals("meta.dav1d.av1.decoder") || !c6k7.A0C)) {
            synchronized (c118085gw.A05) {
                set = (Set) c118085gw.A05.get(str);
            }
            if (set != null) {
                synchronized (set) {
                    if (!set.isEmpty()) {
                        c118085gw.A00--;
                        Iterator it2 = set.iterator();
                        InterfaceC165207nX interfaceC165207nX2 = (InterfaceC165207nX) it2.next();
                        it2.remove();
                        C7B1 c7b15 = c118085gw.A01;
                        if (c7b15 == null) {
                            c7b15 = C154937Lh.A00;
                        }
                        c7b15.A04(num, str, interfaceC165207nX2.hashCode(), z);
                        return interfaceC165207nX2;
                    }
                }
            }
        }
        try {
            C7B1 c7b16 = c118085gw.A01;
            if (c7b16 == null) {
                c7b16 = C154937Lh.A00;
            }
            C6PL c6plA002 = c7b16.A00(num, str, z);
            InterfaceC165207nX interfaceC165207nXA002 = C118095gx.A00(str, z);
            C7B1 c7b17 = c118085gw.A01;
            if (c7b17 == null) {
                c7b17 = C154937Lh.A00;
            }
            c7b17.A03(c6plA002, interfaceC165207nXA002.hashCode());
            return interfaceC165207nXA002;
        } catch (Exception e2) {
            throw new C52306PkL(str, e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x017c, code lost:
    
        if (r5.size() >= r20.A06) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x017e, code lost:
    
        r5.add(r18);
        r17.A00++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009e, code lost:
    
        if (r20.A0L != false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(InterfaceC165207nX interfaceC165207nX, C7B1 c7b1, C6K7 c6k7, Integer num, String str, boolean z) {
        Set setA0x;
        boolean z2;
        if (this.A01 == null) {
            this.A01 = c7b1;
        }
        if (!c6k7.A0J) {
            if (A00(this, c6k7, z) && (!str.equals("meta.dav1d.av1.decoder") || !c6k7.A0C)) {
                synchronized (this) {
                    if (this.A00 < c6k7.A07) {
                        Set hashSet = (Set) this.A05.get(str);
                        if (hashSet == null) {
                            Boolean bool = this.A02;
                            hashSet = (bool == null || !bool.booleanValue()) ? new HashSet() : new CopyOnWriteArraySet();
                            this.A05.put(str, hashSet);
                        }
                        if (hashSet.contains(interfaceC165207nX)) {
                            try {
                                try {
                                    this.A04 = SystemClock.elapsedRealtime();
                                    interfaceC165207nX.reset();
                                    Object obj = this.A01;
                                    if (obj == null) {
                                        obj = C154937Lh.A00;
                                    }
                                    int iHashCode = interfaceC165207nX.hashCode();
                                    if (obj instanceof C115655cG) {
                                        ((C115655cG) obj).A00.ADL(new C6PP(C6PN.A07, num.intValue() != 1 ? C6PO.A02 : C6PO.A03, null, null, iHashCode, RealtimeSinceBootClock.A00.now()));
                                    }
                                    return;
                                } catch (IllegalStateException unused) {
                                    Set set = (Set) this.A05.get(str);
                                    if (set != null && set.remove(interfaceC165207nX)) {
                                        this.A00--;
                                    }
                                    this.A04 = -1L;
                                }
                            } finally {
                                this.A04 = -1L;
                            }
                        } else if (z) {
                        }
                    }
                }
            }
            try {
                if (!c6k7.A0Q || (!z && !c6k7.A0P)) {
                    interfaceC165207nX.stop();
                }
                C7B1 c7b12 = this.A01;
                if (c7b12 == null) {
                    c7b12 = C154937Lh.A00;
                }
                c7b12.A02(interfaceC165207nX.hashCode());
                interfaceC165207nX.release();
                C7B1 c7b13 = this.A01;
                if (c7b13 == null) {
                    c7b13 = C154937Lh.A00;
                }
                c7b13.A01(interfaceC165207nX.hashCode());
                return;
            } catch (Throwable th) {
                C7B1 c7b14 = this.A01;
                if (c7b14 == null) {
                    c7b14 = C154937Lh.A00;
                }
                c7b14.A02(interfaceC165207nX.hashCode());
                interfaceC165207nX.release();
                C7B1 c7b15 = this.A01;
                if (c7b15 == null) {
                    c7b15 = C154937Lh.A00;
                }
                c7b15.A01(interfaceC165207nX.hashCode());
                throw th;
            }
        }
        final C118095gx c118095gx = this.A03;
        C118085gw c118085gw = c118095gx.A02;
        if (A00(c118085gw, c6k7, z) && (!str.equals("meta.dav1d.av1.decoder") || !c6k7.A0C)) {
            boolean z3 = c6k7.A0K;
            if (z3 && !c118095gx.A00) {
                c118095gx.A00 = true;
                Executors.newSingleThreadScheduledExecutor().scheduleAtFixedRate(new Runnable() { // from class: X.RLH
                    public static final String __redex_internal_original_name = "MediaCodecPool$MediaCodecPoolOptimized$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2;
                        InterfaceC165207nX interfaceC165207nX2;
                        C118085gw c118085gw2;
                        Set set2;
                        C118095gx c118095gx2 = c118095gx;
                        ConcurrentLinkedQueue concurrentLinkedQueue = c118095gx2.A01;
                        Iterator it = concurrentLinkedQueue.iterator();
                        while (it.hasNext()) {
                            C7Ri c7Ri = (C7Ri) it.next();
                            try {
                                try {
                                    if (c7Ri.A05) {
                                        try {
                                            try {
                                                c118085gw2 = c118095gx2.A02;
                                                c118085gw2.A04 = SystemClock.elapsedRealtime();
                                                interfaceC165207nX2 = c7Ri.A00;
                                                interfaceC165207nX2.reset();
                                            } catch (Throwable th2) {
                                                th = th2;
                                                c118095gx2.A02.A04 = -1L;
                                                throw th;
                                            }
                                        } catch (IllegalStateException unused2) {
                                            String str3 = c7Ri.A02;
                                            interfaceC165207nX2 = c7Ri.A00;
                                            C118095gx.A02(interfaceC165207nX2, c118095gx2, str3);
                                            c118085gw2 = c118095gx2.A02;
                                        }
                                        c118085gw2.A04 = -1L;
                                        if (c7Ri.A03) {
                                            synchronized (c118085gw2.A05) {
                                                try {
                                                    set2 = (Set) c118085gw2.A05.get(c7Ri.A02);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            }
                                            if (set2 != null) {
                                                synchronized (set2) {
                                                    try {
                                                        set2.add(interfaceC165207nX2);
                                                        c118085gw2.A00++;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        throw th;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        C118095gx.A01(c7Ri.A00, c118095gx2, c7Ri.A01, Boolean.valueOf(c7Ri.A04));
                                    }
                                } catch (Exception e) {
                                    str2 = "MediaCodecPoolOptimized";
                                    Log.w("MediaCodecPoolOptimized", String.format("error-while-release-codec-from-set: %s", e.getMessage()));
                                    try {
                                        synchronized (concurrentLinkedQueue) {
                                            concurrentLinkedQueue.remove(c7Ri);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        Log.w(str2, String.format("error-while-release-codec-from-set-finally: %s", AbstractC50863Ofy.A1a(e)));
                                    }
                                }
                                try {
                                    synchronized (concurrentLinkedQueue) {
                                        concurrentLinkedQueue.remove(c7Ri);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    str2 = "MediaCodecPoolOptimized";
                                    Log.w(str2, String.format("error-while-release-codec-from-set-finally: %s", AbstractC50863Ofy.A1a(e)));
                                }
                            } catch (Throwable th5) {
                                try {
                                    synchronized (concurrentLinkedQueue) {
                                        concurrentLinkedQueue.remove(c7Ri);
                                        throw th5;
                                    }
                                } catch (Exception e4) {
                                    Log.w("MediaCodecPoolOptimized", String.format("error-while-release-codec-from-set-finally: %s", AbstractC50863Ofy.A1a(e4)));
                                    throw th5;
                                }
                            }
                        }
                    }
                }, 5L, Math.max(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, c6k7.A08), TimeUnit.MILLISECONDS);
            }
            boolean z4 = false;
            if (c118085gw.A00 < c6k7.A07) {
                synchronized (c118085gw.A05) {
                    setA0x = (Set) c118085gw.A05.get(str);
                    if (setA0x == null) {
                        Boolean bool2 = c118085gw.A02;
                        setA0x = (bool2 == null || !bool2.booleanValue()) ? AnonymousClass001.A0x() : new CopyOnWriteArraySet();
                        c118085gw.A05.put(str, setA0x);
                    }
                }
                synchronized (setA0x) {
                    if (setA0x.contains(interfaceC165207nX)) {
                        z2 = false;
                    } else if (z) {
                        if (c6k7.A0M) {
                            if (setA0x.size() < c6k7.A06) {
                                z2 = false;
                                z4 = true;
                            }
                        }
                        z2 = true;
                    }
                }
                if (!z2) {
                    try {
                        try {
                            if (!z3) {
                                c118085gw.A04 = SystemClock.elapsedRealtime();
                                interfaceC165207nX.reset();
                                if (z4) {
                                    synchronized (setA0x) {
                                        try {
                                            setA0x.add(interfaceC165207nX);
                                            c118085gw.A00++;
                                        } finally {
                                        }
                                    }
                                }
                                c118085gw.A04 = -1L;
                                return;
                            }
                            C7Ri c7Ri = new C7Ri();
                            c7Ri.A00 = interfaceC165207nX;
                            c7Ri.A01 = c6k7;
                            c7Ri.A02 = str;
                            c7Ri.A04 = z;
                            c7Ri.A03 = z4;
                            c7Ri.A05 = true;
                            ConcurrentLinkedQueue concurrentLinkedQueue = c118095gx.A01;
                            synchronized (concurrentLinkedQueue) {
                                try {
                                    concurrentLinkedQueue.add(c7Ri);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            return;
                        } catch (IllegalStateException unused2) {
                            C118095gx.A02(interfaceC165207nX, c118095gx, str);
                            if (!z3) {
                                c118085gw.A04 = -1L;
                            }
                        }
                    } catch (Throwable th3) {
                        if (z3) {
                            throw th3;
                        }
                        c118085gw.A04 = -1L;
                        throw th3;
                    }
                }
            }
        }
        if (!c6k7.A0K) {
            C118095gx.A01(interfaceC165207nX, c118095gx, c6k7, Boolean.valueOf(z));
            return;
        }
        C7Ri c7Ri2 = new C7Ri();
        c7Ri2.A00 = interfaceC165207nX;
        c7Ri2.A01 = c6k7;
        c7Ri2.A02 = str;
        c7Ri2.A04 = z;
        c7Ri2.A03 = false;
        c7Ri2.A05 = false;
        ConcurrentLinkedQueue concurrentLinkedQueue2 = c118095gx.A01;
        synchronized (concurrentLinkedQueue2) {
            concurrentLinkedQueue2.add(c7Ri2);
        }
    }

    public void A03(boolean z) {
        LinkedList linkedList;
        if (z) {
            C118085gw c118085gw = this.A03.A02;
            synchronized (c118085gw.A05) {
                Iterator itA0u = C18O.A0u(c118085gw.A05);
                linkedList = null;
                while (itA0u.hasNext()) {
                    Set<InterfaceC165207nX> set = (Set) itA0u.next();
                    for (InterfaceC165207nX interfaceC165207nX : set) {
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                        }
                        linkedList.add(interfaceC165207nX);
                    }
                    set.clear();
                }
                c118085gw.A05.clear();
                c118085gw.A00 = 0;
            }
            if (linkedList == null) {
                return;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                InterfaceC165207nX interfaceC165207nX2 = (InterfaceC165207nX) it.next();
                try {
                    try {
                        interfaceC165207nX2.stop();
                        interfaceC165207nX2.release();
                    } catch (Throwable th) {
                        interfaceC165207nX2.release();
                        throw th;
                    }
                } catch (Exception unused) {
                }
            }
        } else {
            synchronized (this) {
                Iterator itA0u2 = C18O.A0u(this.A05);
                linkedList = null;
                while (itA0u2.hasNext()) {
                    Set<InterfaceC165207nX> set2 = (Set) itA0u2.next();
                    for (InterfaceC165207nX interfaceC165207nX3 : set2) {
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                        }
                        linkedList.add(interfaceC165207nX3);
                    }
                    set2.clear();
                }
                this.A05.clear();
                this.A00 = 0;
            }
            if (linkedList == null) {
                return;
            }
            Iterator it2 = linkedList.iterator();
            while (it2.hasNext()) {
                InterfaceC165207nX interfaceC165207nX4 = (InterfaceC165207nX) it2.next();
                try {
                    try {
                        interfaceC165207nX4.stop();
                        interfaceC165207nX4.release();
                    } catch (Throwable th2) {
                        interfaceC165207nX4.release();
                        throw th2;
                    }
                } catch (Exception unused2) {
                }
            }
        }
        linkedList.clear();
    }
}
