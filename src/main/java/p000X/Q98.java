package p000X;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Q98 {
    public static final C52608PqF A00() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 120L, timeUnit, new LinkedBlockingDeque(), RYP.A00);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 120L, timeUnit, new LinkedBlockingDeque(), RYQ.A00);
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        C52608PqF c52608PqF = new C52608PqF();
        c52608PqF.A01 = threadPoolExecutor;
        c52608PqF.A00 = threadPoolExecutor2;
        c52608PqF.A03 = new AtomicLong(-1L);
        c52608PqF.A02 = new AtomicInteger();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52608PqF;
    }
}
