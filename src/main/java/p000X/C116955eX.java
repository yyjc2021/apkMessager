package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.5eX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116955eX {
    public static long A00 = -1;
    public static long A01 = -1;
    public static Handler A02;
    public static HandlerThread A03;
    public static boolean A05;
    public static final C116955eX A06 = new C116955eX();
    public static Runnable A04 = new Runnable() { // from class: X.5eY
        public static final String __redex_internal_original_name = "SmartPlayerActions$smartActionRunnable$1";

        /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #1 {all -> 0x008a, blocks: (B:25:0x0058, B:27:0x005c, B:31:0x0077, B:39:0x0089, B:28:0x005d, B:30:0x0071, B:35:0x0083, B:36:0x0086, B:29:0x0065), top: B:44:0x0058, inners: #0 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            C116395db c116395db;
            C116955eX c116955eX = C116955eX.A06;
            int iA01 = AbstractC116675e3.A01(EnumC116765eC.A03, AbstractC116675e3.A04, true);
            C115635cD c115635cDA02 = C115635cD.A02();
            if (iA01 >= 1) {
                if (c115635cDA02 != null) {
                    C116395db c116395db2 = c115635cDA02.A0g;
                    if ((c116395db2 != null ? c116395db2.A03.A03() : c115635cDA02.A0M.playerPoolSize) != iA01) {
                    }
                } else if (C116955eX.A01 <= 0) {
                    AtomicInteger atomicInteger = C116955eX.A08;
                    if (atomicInteger.get() <= 0) {
                        if (c115635cDA02 != null) {
                            C116395db c116395db3 = c115635cDA02.A0g;
                            atomicInteger.set(c116395db3 != null ? c116395db3.A03.A03() : c115635cDA02.A0M.playerPoolSize);
                            C0T6.A01("HeroManager.forceUpdatePlayerPoolSize", 1106801200);
                            try {
                                c116395db = c115635cDA02.A0g;
                                if (c116395db != null) {
                                    synchronized (c116395db) {
                                        C0T6.A01("HeroServicePlayerPool.forceUpdatePlayerPoolSize", -220010838);
                                        try {
                                            c116395db.A03.A08(iA01);
                                            c116395db.A02("resize", iA01);
                                            C0T6.A00(103993996);
                                        } catch (Throwable th) {
                                            C0T6.A00(-62967204);
                                            throw th;
                                        }
                                    }
                                }
                                C0T6.A00(272388568);
                            } catch (Throwable th2) {
                                C0T6.A00(-17652601);
                                throw th2;
                            }
                        }
                    } else if (c115635cDA02 != null) {
                        C0T6.A01("HeroManager.forceUpdatePlayerPoolSize", 1106801200);
                        c116395db = c115635cDA02.A0g;
                        if (c116395db != null) {
                        }
                        C0T6.A00(272388568);
                    }
                }
            }
            c116955eX.A00();
        }
    };
    public static final AtomicReference A09 = new AtomicReference();
    public static final AtomicInteger A08 = new AtomicInteger(-1);
    public static final AtomicInteger A07 = new AtomicInteger(-1);

    public final void A00() {
        if (A01 > 0) {
            if (A02 == null) {
                synchronized (this) {
                    if (A02 == null) {
                        HandlerThread handlerThreadA08 = A03;
                        if (handlerThreadA08 == null) {
                            handlerThreadA08 = AbstractC93744aC.A08("SmartPlayerActions", 10);
                            handlerThreadA08.start();
                            A03 = handlerThreadA08;
                        }
                        Looper looper = handlerThreadA08.getLooper();
                        A02 = looper != null ? new Handler(looper) : null;
                    }
                }
            }
            Handler handler = A02;
            if (handler != null) {
                Runnable runnable = A04;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, A01);
            }
        }
    }
}
