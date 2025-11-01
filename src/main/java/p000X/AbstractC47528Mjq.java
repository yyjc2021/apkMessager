package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mjq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47528Mjq {
    public static final ExecutorService A00;

    static {
        OHY ohy = new OHY();
        ohy.A02 = new AtomicInteger();
        ohy.A01 = Executors.defaultThreadFactory();
        ohy.A00 = "GAC_Executor";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ohy);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        A00 = Executors.unconfigurableExecutorService(threadPoolExecutor);
    }
}
