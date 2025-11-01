package com.facebook.msys.mci;

import android.os.Process;
import android.util.Pair;
import com.facebook.msys.mci.Execution;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11170Te;
import p000X.AbstractRunnableC50869Og6;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0w1;
import p000X.C1HP;
import p000X.C1RJ;
import p000X.C30861Py;

/* loaded from: classes2.dex */
public class Execution {
    public static volatile boolean sInitialized;
    public static final ThreadLocal sThreadLocalExecutionContext;
    public static final ConcurrentHashMap sThreadPriorityMap;

    static {
        C30861Py.A00();
        sThreadPriorityMap = new ConcurrentHashMap();
        sThreadLocalExecutionContext = new ThreadLocal() { // from class: X.1R5
            @Override // java.lang.ThreadLocal
            public /* bridge */ /* synthetic */ Object initialValue() {
                return Pair.create(Integer.valueOf(Execution.nativeGetExecutionContext()), Execution.nativeGetSessionedExecutionKey());
            }
        };
    }

    public static native void endFlowTracking(int i, int i2);

    @Deprecated
    public static void execute(AbstractRunnableC50869Og6 abstractRunnableC50869Og6, AccountSession accountSession, int i, int i2, long j, boolean z) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                executeInternal(abstractRunnableC50869Og6, accountSession, i, 0, 0L, true);
                return;
            default:
                throw AbstractC10760Rg.A05("Execution context ", AnonymousClass000.A00(22), i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0024, code lost:
    
        if (r6.getSessionedExecutionKey() == r1.longValue()) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void executeInternal(AbstractRunnableC50869Og6 abstractRunnableC50869Og6, AccountSession accountSession, int i, int i2, long j, boolean z) {
        String string = abstractRunnableC50869Og6.toString();
        if (!sInitialized) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Execution was called by ", string, " but was not initialized before being used"));
        }
        if (z && getExecutionContext() == i) {
            Long sessionedExecutionKey = getSessionedExecutionKey();
            if (sessionedExecutionKey != null) {
                if (accountSession == null) {
                    throw AnonymousClass001.A0R("Account Session must be non-null for sessioned execution contexts");
                }
            }
            abstractRunnableC50869Og6.run();
            return;
        }
        if ((i == 2 || i == 6 || i == 5 || i == 7) && accountSession == null) {
            throw AnonymousClass001.A0R("Account Session must be non-null for sessioned execution contexts");
        }
        if (!nativeScheduleTask(abstractRunnableC50869Og6, accountSession, i, i2, j / 1000.0d, abstractRunnableC50869Og6.toString())) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("UNKNOWN execution context ", i));
        }
    }

    public static void executeOnMainContext(AbstractRunnableC50869Og6 abstractRunnableC50869Og6, int i, long j, boolean z) {
        executeInternal(abstractRunnableC50869Og6, null, 1, i, j, z);
    }

    public static void executeOnNetworkContext(AbstractRunnableC50869Og6 abstractRunnableC50869Og6, int i, long j, boolean z) {
        executeInternal(abstractRunnableC50869Og6, null, 3, i, 0L, z);
    }

    public static void executeOnUtilityContext(AbstractRunnableC50869Og6 abstractRunnableC50869Og6, int i, long j, boolean z) {
        executeInternal(abstractRunnableC50869Og6, null, 4, 0, 0L, z);
    }

    public static int getExecutionContext() {
        Pair pair = (Pair) sThreadLocalExecutionContext.get();
        if (!sInitialized || pair == null) {
            return 0;
        }
        return ((Number) pair.first).intValue();
    }

    public static native boolean getIsUserScopedExecutionExperimentValue();

    public static Long getSessionedExecutionKey() {
        Pair pair = (Pair) sThreadLocalExecutionContext.get();
        if (!sInitialized || pair == null) {
            return null;
        }
        return (Long) pair.second;
    }

    public static int getThreadPriority(int i) {
        return C1RJ.A00(i);
    }

    public static synchronized boolean initialize(Integer num, Executor executor) {
        AbstractC11170Te.A02("Execution.initialize", 1713876903);
        try {
            if (sInitialized) {
                AbstractC11170Te.A00(-675244263);
                return false;
            }
            if (num != null) {
                C1RJ.A01.set(num.intValue());
            }
            nativeInitialize();
            sInitialized = true;
            AbstractC11170Te.A00(554534967);
            return true;
        } catch (Throwable th) {
            AbstractC11170Te.A00(-119872008);
            throw th;
        }
    }

    public static boolean isMCPEnabledForExecution() {
        return C1HP.A00(14);
    }

    public static native int nativeGetExecutionContext();

    public static native Long nativeGetSessionedExecutionKey();

    public static native void nativeInitialize();

    public static native void nativeResetExecutorsTestingOnly();

    public static native boolean nativeScheduleTask(Runnable runnable, AccountSession accountSession, int i, int i2, double d, String str);

    public static native void nativeStartExecutor(long j);

    public static native void resetFlowTrackingInCurrentThread();

    public static native void setUserScopedExecutionExperimentValue(boolean z);

    public static void startExecutorThread(long j, int i, String str) {
        new Thread(C0w1.A01(new Runnable() { // from class: X.1RF
            public static final String __redex_internal_original_name = "Execution$1";
            public final /* synthetic */ int A00;
            public final /* synthetic */ long A01;

            public C1RF(int i2, long j2) {
                i = i2;
                j = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int i2 = C1RJ.A01.get();
                if (i2 != Integer.MIN_VALUE) {
                    AbstractC13400bm.A00(i2, 1424215023);
                }
                ConcurrentHashMap concurrentHashMap = Execution.sThreadPriorityMap;
                Integer numValueOf = Integer.valueOf(i);
                if (concurrentHashMap.get(numValueOf) != null) {
                    AbstractC13400bm.A00(AnonymousClass001.A01(concurrentHashMap.get(numValueOf)), 2078504864);
                }
                List list = (List) C1RJ.A00.get(numValueOf);
                C1RM.A00(list);
                C18N.A1S(list, Process.myTid());
                Execution.nativeStartExecutor(j);
            }
        }, "MCIExecution", 0), AbstractC10760Rg.A0Z(str, "Context")).start();
    }

    public static native void startFlowTracking(int i, int i2, String str);

    public static synchronized boolean initialize() {
        return initialize(null, null);
    }
}
