package p000X;

import android.content.Context;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.TMm */
/* loaded from: classes11.dex */
public final class C58541TMm {
    public static volatile ScheduledExecutorService A0I;
    public int A00;
    public Context A01;
    public PowerManager.WakeLock A02;
    public WorkSource A03;
    public U75 A04;
    public C59552TsC A05;
    public Object A06;
    public String A07;
    public Map A08;
    public Set A09;
    public ScheduledExecutorService A0A;
    public AtomicInteger A0B;
    public boolean A0C;
    public int A0D;
    public long A0E;
    public Future A0F;
    public static final long A0H = TimeUnit.DAYS.toMillis(366);
    public static final Object A0G = AnonymousClass001.A0S();

    public static final void A00(C58541TMm c58541TMm) {
        synchronized (c58541TMm.A06) {
            if (c58541TMm.A02()) {
                if (c58541TMm.A0C) {
                    int i = c58541TMm.A00 - 1;
                    c58541TMm.A00 = i;
                    if (i <= 0) {
                    }
                } else {
                    c58541TMm.A00 = 0;
                }
                Set set = c58541TMm.A09;
                if (!set.isEmpty()) {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(set);
                    set.clear();
                    if (arrayListA0v.size() > 0) {
                        arrayListA0v.get(0);
                        throw null;
                    }
                }
                Map map = c58541TMm.A08;
                Iterator itA0u = C18O.A0u(map);
                while (itA0u.hasNext()) {
                    ((TBN) itA0u.next()).A00 = 0;
                }
                map.clear();
                Future future = c58541TMm.A0F;
                if (future != null) {
                    future.cancel(false);
                    c58541TMm.A0F = null;
                    c58541TMm.A0E = 0L;
                }
                c58541TMm.A0D = 0;
                PowerManager.WakeLock wakeLock = c58541TMm.A02;
                if (wakeLock.isHeld()) {
                    try {
                        try {
                            C0HT.A01(wakeLock);
                            if (c58541TMm.A05 != null) {
                                c58541TMm.A05 = null;
                            }
                        } catch (RuntimeException e) {
                            if (!e.getClass().equals(RuntimeException.class)) {
                                throw e;
                            }
                            Log.e("WakeLock", String.valueOf(c58541TMm.A07).concat(" failed to release!"), e);
                            if (c58541TMm.A05 != null) {
                                c58541TMm.A05 = null;
                            }
                        }
                    } catch (Throwable th) {
                        if (c58541TMm.A05 == null) {
                            throw th;
                        }
                        c58541TMm.A05 = null;
                        throw th;
                    }
                } else {
                    Log.e("WakeLock", String.valueOf(c58541TMm.A07).concat(" should be held!"));
                }
            }
        }
    }

    public void A01() {
        this.A0B.incrementAndGet();
        long jMin = Math.min(1000L, Math.max(Math.min(Long.MAX_VALUE, A0H), 1L));
        synchronized (this.A06) {
            if (!A02()) {
                this.A05 = C59552TsC.A00;
                C0HT.A00(this.A02);
                SystemClock.elapsedRealtime();
            }
            this.A00++;
            this.A0D++;
            if (this.A0C) {
                TextUtils.isEmpty(null);
            }
            Map map = this.A08;
            TBN tbn = (TBN) map.get(null);
            if (tbn == null) {
                tbn = new TBN();
                map.put(null, tbn);
            }
            tbn.A00++;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = Long.MAX_VALUE - jElapsedRealtime > jMin ? jElapsedRealtime + jMin : Long.MAX_VALUE;
            if (j > this.A0E) {
                this.A0E = j;
                Future future = this.A0F;
                if (future != null) {
                    future.cancel(false);
                }
                ScheduledExecutorService scheduledExecutorService = this.A0A;
                RunnableC59573Tsg runnableC59573Tsg = new RunnableC59573Tsg();
                runnableC59573Tsg.A00 = this;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0F = scheduledExecutorService.schedule(runnableC59573Tsg, jMin, TimeUnit.MILLISECONDS);
            }
        }
    }

    public boolean A02() {
        boolean zA1T;
        synchronized (this.A06) {
            zA1T = C18O.A1T(this.A00);
        }
        return zA1T;
    }
}
