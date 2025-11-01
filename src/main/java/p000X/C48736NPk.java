package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.play_billing.zzs;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.NPk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48736NPk {
    public int A00;
    public Context A01;
    public Handler A02;
    public MOE A03;
    public OZV A04;
    public String A05;
    public ExecutorService A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public volatile int A0J;
    public volatile NRC A0K;
    public volatile MUj A0L;
    public volatile zzs A0M;

    public C48736NPk() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final NEj A00(C48736NPk c48736NPk) {
        return (c48736NPk.A0J == 0 || c48736NPk.A0J == 3) ? AbstractC47632Mlb.A0E : AbstractC47632Mlb.A0C;
    }

    public static final Future A01(Handler handler, C48736NPk c48736NPk, Runnable runnable, Callable callable, long j) {
        ExecutorService executorServiceNewFixedThreadPool = c48736NPk.A06;
        if (executorServiceNewFixedThreadPool == null) {
            int i = NQ8.A00;
            OHW ohw = new OHW();
            ohw.A00 = Executors.defaultThreadFactory();
            ohw.A01 = new AtomicInteger(1);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(i, ohw);
            c48736NPk.A06 = executorServiceNewFixedThreadPool;
        }
        try {
            Future futureSubmit = executorServiceNewFixedThreadPool.submit(callable);
            RunnableC49963O6a runnableC49963O6a = new RunnableC49963O6a();
            runnableC49963O6a.A01 = futureSubmit;
            runnableC49963O6a.A00 = runnable;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            handler.postDelayed(runnableC49963O6a, (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            NQ8.A0B("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static Future A02(C48736NPk c48736NPk, Runnable runnable, Callable callable) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A01(Looper.myLooper() == null ? c48736NPk.A02 : new Handler(Looper.myLooper()), c48736NPk, runnable, callable, LocationComponentOptions.STALE_STATE_DELAY_MS);
    }

    public static void A03(C48736NPk c48736NPk) {
        c48736NPk.A01.getPackageName();
    }

    public static final void A04(C48736NPk c48736NPk, NEj nEj) {
        if (Thread.interrupted()) {
            return;
        }
        Handler handler = c48736NPk.A02;
        O6X o6x = new O6X();
        o6x.A00 = c48736NPk;
        o6x.A01 = nEj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        handler.post(o6x);
    }

    public static final void A05(C48736NPk c48736NPk, NEj nEj) {
        int i = nEj.A00;
        PN9 pn9 = null;
        PN7 pn7 = null;
        NH8 nh8 = NH8.$redex_init_class;
        if (i == 0) {
            try {
                C51914PMv c51914PMvA00 = PN7.A00();
                c51914PMvA00.A08(5);
                C51913PMu c51913PMuA00 = PN6.A00();
                c51913PMuA00.A08();
                c51914PMvA00.A09((PN6) c51913PMuA00.A04());
                pn7 = (PN7) c51914PMvA00.A04();
            } catch (Exception e) {
                NQ8.A0B("BillingLogger", "Unable to create logging payload", e);
            }
            A07(c48736NPk, pn7);
            return;
        }
        try {
            C51915PMw c51915PMwA00 = PN9.A00();
            C51917PMy c51917PMyA00 = PNA.A00();
            c51917PMyA00.A08(nEj.A00);
            c51917PMyA00.A0B(nEj.A01);
            c51917PMyA00.A09(20);
            c51915PMwA00.A09(c51917PMyA00);
            c51915PMwA00.A08(5);
            C51913PMu c51913PMuA002 = PN6.A00();
            c51913PMuA002.A08();
            c51915PMwA00.A0A((PN6) c51913PMuA002.A04());
            pn9 = (PN9) c51915PMwA00.A04();
        } catch (Exception e2) {
            NQ8.A0B("BillingLogger", "Unable to create logging payload", e2);
        }
        c48736NPk.A04.DNo(pn9, c48736NPk.A00);
    }

    public static void A06(C48736NPk c48736NPk, NEj nEj, int i, int i2) {
        c48736NPk.A04.DNo(NH8.A00(nEj, i, i2), c48736NPk.A00);
    }

    public static final void A07(C48736NPk c48736NPk, PN7 pn7) {
        OZV ozv = c48736NPk.A04;
        int i = c48736NPk.A00;
        C48939Ndj c48939Ndj = (C48939Ndj) ozv;
        try {
            C51916PMx c51916PMx = (C51916PMx) c48939Ndj.A01.A0J();
            c51916PMx.A09(i);
            c48939Ndj.A01 = (PN8) c51916PMx.A04();
            c48939Ndj.DNv(pn7);
        } catch (Throwable th) {
            NQ8.A0B("BillingLogger", "Unable to log.", th);
        }
    }

    public final boolean A08() {
        return (this.A0J != 2 || this.A0M == null || this.A0K == null) ? false : true;
    }
}
