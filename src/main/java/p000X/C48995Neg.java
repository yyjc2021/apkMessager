package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Neg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48995Neg implements InterfaceC55855Rr7 {
    public WeakHashMap A00;
    public ScheduledThreadPoolExecutor A01;

    @Override // p000X.InterfaceC55855Rr7
    public synchronized void A4v(OGP ogp) {
        Future<?> futureSubmit;
        if (ogp.A01 > 0) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.A01;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            futureSubmit = scheduledThreadPoolExecutor.schedule(ogp, ogp.getDelay(timeUnit), timeUnit);
        } else {
            futureSubmit = this.A01.submit(ogp);
        }
        this.A00.put(futureSubmit, ogp);
    }

    @Override // p000X.InterfaceC55855Rr7
    public void AE2(OGP ogp) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (this) {
            Iterator<Runnable> it = this.A01.getQueue().iterator();
            while (it.hasNext()) {
                Runnable runnableA0g = AbstractC44810L6p.A0g(it);
                if (runnableA0g instanceof Future) {
                    Future future = (Future) runnableA0g;
                    WeakHashMap weakHashMap = this.A00;
                    OGP ogp2 = (OGP) weakHashMap.get(future);
                    if (ogp2 != null && ogp2 == ogp) {
                        weakHashMap.remove(future);
                        future.cancel(false);
                        arrayListA0t.add(ogp2);
                    }
                }
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            ((OGP) it2.next()).A00();
        }
    }

    @Override // p000X.InterfaceC55855Rr7
    public void AEG(String str) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (this) {
            Iterator<Runnable> it = this.A01.getQueue().iterator();
            while (it.hasNext()) {
                Runnable runnableA0g = AbstractC44810L6p.A0g(it);
                if (runnableA0g instanceof Future) {
                    Future future = (Future) runnableA0g;
                    WeakHashMap weakHashMap = this.A00;
                    OGP ogp = (OGP) weakHashMap.get(future);
                    if (ogp != null && str.equals(ogp.A02)) {
                        weakHashMap.remove(future);
                        future.cancel(false);
                        arrayListA0t.add(ogp);
                    }
                }
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            ((OGP) it2.next()).A00();
        }
    }
}
