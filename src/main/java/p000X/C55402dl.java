package p000X;

import com.facebook.common.memory.leaklistener.core.KeyedWeakReference;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.proxygen.LigerSamplePolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.2dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55402dl {
    public C4HX A00;
    public ScheduledFuture A03;
    public final ScheduledExecutorService A06;
    public final Runnable A05 = new Runnable() { // from class: X.2dm
        public static final String __redex_internal_original_name = "MemoryLeakHelper$1";

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            ArrayList arrayListA0t;
            C18960nH.A03(C55402dl.class, "Detecting leaks");
            Runtime.getRuntime().gc();
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
            Runtime.getRuntime().runFinalization();
            C55402dl c55402dl = this.A00;
            synchronized (c55402dl) {
                WeakHashMap weakHashMap = c55402dl.A02;
                if (weakHashMap.isEmpty()) {
                    c55402dl.A03 = null;
                    C4HX c4hx = c55402dl.A00;
                    if (c4hx != null) {
                        c4hx.CHf();
                    }
                    return;
                }
                synchronized (c55402dl) {
                    arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    long jNow = c55402dl.A01.now();
                    Iterator itA10 = AnonymousClass001.A10(weakHashMap);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        Object key = entryA13.getKey();
                        KeyedWeakReference keyedWeakReference = (KeyedWeakReference) entryA13.getValue();
                        if (jNow - keyedWeakReference.mTimestamp <= (c55402dl.A04 ? 500L : LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) || keyedWeakReference.mCanary.get() != null) {
                            key.toString();
                        } else {
                            key.toString();
                            arrayListA0t.add(keyedWeakReference);
                            arrayListA0t2.add(new WeakReference(key));
                        }
                    }
                    Iterator it = arrayListA0t2.iterator();
                    while (it.hasNext()) {
                        Object obj = ((WeakReference) it.next()).get();
                        if (obj != null) {
                            weakHashMap.remove(obj);
                        }
                    }
                }
                C4HX c4hx2 = c55402dl.A00;
                if (c4hx2 != null) {
                    if (arrayListA0t.isEmpty()) {
                        c4hx2.CHf();
                    } else {
                        c4hx2.CBW(arrayListA0t);
                    }
                }
                synchronized (c55402dl) {
                    c55402dl.A03 = null;
                }
            }
        }
    };
    public boolean A04 = false;
    public WeakHashMap A02 = new WeakHashMap();
    public C0Js A01 = RealtimeSinceBootClock.A00;

    public C55402dl(C4HX c4hx, ScheduledExecutorService scheduledExecutorService) {
        this.A06 = scheduledExecutorService;
        this.A00 = c4hx;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.2dl) */
    public static synchronized void A00(C55402dl c55402dl, Object obj, Map map) {
        synchronized (c55402dl) {
            WeakHashMap weakHashMap = c55402dl.A02;
            if (weakHashMap.containsKey(obj)) {
                C18960nH.A0B(C55402dl.class, "Already tracking %s ?", obj.toString());
            } else {
                obj.toString();
                weakHashMap.put(obj, new KeyedWeakReference(obj, c55402dl.A01.now(), map, null));
            }
        }
    }
}
