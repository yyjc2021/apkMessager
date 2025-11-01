package p000X;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.facebook.acra.anr.multisignal.MultiSignalANRDetector;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0gX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16130gX {
    public static int A0J = -1;
    public static boolean A0K;
    public static final C15990gJ A0L = new C15990gJ();
    public static volatile C16130gX A0M;
    public final C14470de A02;
    public final String A03;
    public final String A04;
    public final ExecutorService A07;
    public final Context A0E;
    public volatile C0MI A0I;
    public final ThreadLocal A05 = new ThreadLocal();
    public final ReentrantLock A0D = new ReentrantLock();
    public final ReentrantLock A0C = new ReentrantLock();
    public final C0SJ A01 = new C0SJ(0);
    public final C0SN A00 = new C0SN(0);
    public final ArrayList A06 = AnonymousClass001.A0t();
    public final AtomicInteger A0A = new AtomicInteger();
    public final AtomicInteger A09 = new AtomicInteger();
    public final AtomicInteger A0H = new AtomicInteger();
    public final AtomicBoolean A08 = new AtomicBoolean();
    public final AtomicBoolean A0G = new AtomicBoolean();
    public final AtomicReference A0B = new AtomicReference();
    public final ConditionVariable A0F = new ConditionVariable(false);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.0gX) */
    public static final synchronized void A00(C16130gX c16130gX) {
        synchronized (c16130gX) {
            AtomicBoolean atomicBoolean = c16130gX.A08;
            if (atomicBoolean.get() && A0M != null) {
                int i = c16130gX.A0A.get();
                if (i == 0) {
                    C18960nH.A0F(c16130gX.A03, "All work finished.");
                    c16130gX.A07.shutdown();
                    c16130gX.A0F.open();
                    synchronized (C15980gI.class) {
                        if (!C15980gI.A01) {
                            C15980gI.A01 = true;
                            C15980gI.A00();
                        }
                    }
                    C0MI c0mi = c16130gX.A0I;
                    if (c0mi != null) {
                        c0mi.Cey();
                    }
                    A0M = null;
                } else {
                    C18960nH.A0O(c16130gX.A03, "Not shutting down because there are %d pending tasks", Integer.valueOf(i));
                }
            } else if (A0M == null) {
                C18960nH.A0F(c16130gX.A03, "Already shutdown (because instance is null)");
            } else if (!atomicBoolean.get()) {
                C18960nH.A0F(c16130gX.A03, "Not shutting down because shutdown latch is not set.");
            }
        }
    }

    public final void A01(InterfaceC16080gS interfaceC16080gS, String str, int[] iArr, int[] iArr2, int i, boolean z) {
        StringBuilder sb;
        boolean z2 = this.A08.get();
        String str2 = this.A04;
        if (z2) {
            sb = new StringBuilder();
            sb.append("Call to schedule after shutdown: ");
            sb.append(i);
            sb.append(':');
            sb.append(str);
            sb.append(", deps=");
            String string = Arrays.toString(iArr);
            C24750yX.A0C(string);
            sb.append(string);
            C18960nH.A0N(str2, sb.toString(), Integer.valueOf(i), str);
        } else {
            sb = new StringBuilder();
            sb.append("Schedule ");
            sb.append(i);
            sb.append(':');
            sb.append(str);
            sb.append(", deps=");
            String string2 = Arrays.toString(iArr);
            C24750yX.A0C(string2);
            sb.append(string2);
            sb.append(" (");
            sb.append(this.A0A.get());
            sb.append(" pending tasks)");
            C18960nH.A0F(str2, sb.toString());
        }
        if (!this.A0G.getAndSet(true)) {
            this.A07.execute(new AbstractRunnableC16000gK() { // from class: X.0gL
                public static final String __redex_internal_original_name = "AppInitScheduler$DeadlockMonitorRunnable";

                {
                    super(-1);
                }

                @Override // java.lang.Runnable
                public void run() {
                    final C0NX c0nx;
                    C16130gX c16130gX = this.A00;
                    String str3 = c16130gX.A03;
                    C18960nH.A0F(str3, "DeadlockMonitor active...");
                    int i2 = 0;
                    while (true) {
                        if (c16130gX.A08.get() && c16130gX.A0A.get() == 0) {
                            C18960nH.A0F(str3, "DeadlockMonitor exiting.");
                            return;
                        }
                        AbstractC14480df.A01("DeadlockMonitor.sleep");
                        try {
                            try {
                                Thread.sleep(1000L);
                                AbstractC14480df.A00();
                                int i3 = i2 + 1;
                                AbstractC14480df.A01(AbstractC10760Rg.A0V("DeadlockMonitor.tick", i2));
                                ReentrantLock reentrantLock = c16130gX.A0C;
                                reentrantLock.lock();
                                try {
                                    C16030gN[] c16030gNArr = (C16030gN[]) c16130gX.A00.toArray(new C16030gN[0]);
                                    reentrantLock.unlock();
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    for (C16030gN c16030gN : c16030gNArr) {
                                        long j = jUptimeMillis - c16030gN.A06;
                                        if (j > 1000) {
                                            C18960nH.A0O(str3, "  Waiting on %s for %dms...", c16030gN.A03, Long.valueOf(j));
                                        }
                                        if (!c16030gN.A09 && j > 45000) {
                                            c16030gN.A09 = true;
                                            final String str4 = c16030gN.A03;
                                            C18960nH.A0N(str3, "%s runtime has exceeded %dms.", str4, 45000);
                                            final String strValueOf = String.valueOf(c16130gX.A0B.get());
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put("did_throw_in", strValueOf);
                                            mapA0w.put("task_thread_id", String.valueOf(c16030gN.A07));
                                            Thread thread = c16030gN.A08;
                                            if (thread != null) {
                                                StringBuilder sbA0l = AnonymousClass001.A0l(1024);
                                                C09U c09uA00 = C09T.A00(thread.getStackTrace());
                                                while (c09uA00.hasNext()) {
                                                    AnonymousClass001.A1H(sbA0l, (StackTraceElement) c09uA00.next());
                                                    sbA0l.append("\n");
                                                }
                                                mapA0w.put("task_thread_stack", sbA0l.toString());
                                                mapA0w.put("task_thread_is_interrupted", String.valueOf(thread.isInterrupted()));
                                                mapA0w.put("task_thread_state", thread.getState().toString());
                                            }
                                            final long j2 = c16030gN.A07;
                                            C24750yX.A0G(strValueOf, 2);
                                            String strA0Z = AbstractC10760Rg.A0Z("init_anr_", str4);
                                            String strA0G = AbstractC10760Rg.A0G(45000, str4, " runtime has exceeded ", "ms.");
                                            HashMap mapA0w2 = AnonymousClass001.A0w();
                                            mapA0w2.putAll(mapA0w);
                                            C20500pw.A03(ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT, "", mapA0w2);
                                            C20500pw.A04(strA0Z, strA0G, mapA0w2);
                                            C20500pw.A05(mapA0w2);
                                            C20500pw.A00().A06("android_large_soft_error", mapA0w2);
                                            InterfaceC12750aj interfaceC12750aj = AbstractC16190gd.A01;
                                            if (interfaceC12750aj != null && (c0nx = (C0NX) interfaceC12750aj.get()) != null) {
                                                MultiSignalANRDetector.getTraceDataFromHook(new MultiSignalANRDetector.TraceDataHook() { // from class: X.0gc
                                                    @Override // com.facebook.acra.anr.multisignal.MultiSignalANRDetector.TraceDataHook
                                                    public final void handleTracesExternally(final String str5) {
                                                        Executor executor;
                                                        InterfaceC12750aj interfaceC12750aj2 = AbstractC16190gd.A00;
                                                        if (interfaceC12750aj2 == null || (executor = (Executor) interfaceC12750aj2.get()) == null) {
                                                            return;
                                                        }
                                                        final C0NX c0nx2 = c0nx;
                                                        final long j3 = j2;
                                                        final String str6 = str4;
                                                        final String str7 = strValueOf;
                                                        executor.execute(new Runnable() { // from class: X.0gb
                                                            public static final String __redex_internal_original_name = "AppInitSchedulerThunk$reportDeadlock$1$1$1";

                                                            @Override // java.lang.Runnable
                                                            public final void run() throws IOException {
                                                                boolean z3;
                                                                InterfaceC09250Jq interfaceC09250JqACl;
                                                                C0NX c0nx3 = c0nx2;
                                                                String str8 = str5;
                                                                long j4 = j3;
                                                                String str9 = str6;
                                                                String str10 = str7;
                                                                if (str8 == null) {
                                                                    interfaceC09250JqACl = c0nx3.ACl(str9, 817903785);
                                                                    interfaceC09250JqACl.A8d("tracesFilePathWasNull", true);
                                                                    interfaceC09250JqACl.A8b("task_thread_id", j4);
                                                                } else {
                                                                    StringBuilder sbA0l2 = AnonymousClass001.A0l(65536);
                                                                    char[] cArr = new char[4096];
                                                                    try {
                                                                        FileReader fileReader = new FileReader(str8);
                                                                        try {
                                                                            int i4 = fileReader.read(cArr);
                                                                            while (true) {
                                                                                z3 = false;
                                                                                if (i4 <= 0) {
                                                                                    break;
                                                                                }
                                                                                sbA0l2.append(cArr, 0, i4);
                                                                                i4 = fileReader.read(cArr);
                                                                            }
                                                                            fileReader.close();
                                                                        } finally {
                                                                        }
                                                                    } catch (IOException unused) {
                                                                        z3 = true;
                                                                    }
                                                                    interfaceC09250JqACl = c0nx3.ACl(str9, 817903785);
                                                                    interfaceC09250JqACl.A8c("thread_dump", sbA0l2.toString());
                                                                    interfaceC09250JqACl.A8b("task_thread_id", j4);
                                                                    interfaceC09250JqACl.A8d("thread_data_read_failed", z3);
                                                                    interfaceC09250JqACl.A8c("did_throw_in", str10);
                                                                }
                                                                interfaceC09250JqACl.report();
                                                            }
                                                        });
                                                    }
                                                });
                                            }
                                        }
                                    }
                                    AbstractC14480df.A00();
                                    if (AbstractC16190gd.A02) {
                                        AbstractC24410xi.A00();
                                    }
                                    i2 = i3;
                                } catch (Throwable th) {
                                    reentrantLock.unlock();
                                    throw th;
                                }
                            } catch (InterruptedException e) {
                                C18960nH.A0H(str3, "DeadlockMonitor interrupted", e);
                                AbstractC14480df.A00();
                                return;
                            }
                        } catch (Throwable th2) {
                            AbstractC14480df.A00();
                            throw th2;
                        }
                    }
                }
            });
        }
        this.A0A.getAndIncrement();
        if (z) {
            this.A09.getAndIncrement();
        }
        C16030gN c16030gN = new C16030gN(interfaceC16080gS, this, str, iArr2, i, this.A0H.getAndIncrement(), z);
        ReentrantLock reentrantLock = this.A0D;
        reentrantLock.lock();
        if (iArr != null) {
            try {
                int length = iArr.length;
                if (length != 0) {
                    int i2 = 0;
                    do {
                        int i3 = iArr[i2];
                        C0SJ c0sj = this.A01;
                        Integer numValueOf = Integer.valueOf(i3);
                        C16110gV c16110gV = (C16110gV) c0sj.get(numValueOf);
                        if (c16110gV == null) {
                            c16110gV = new C16110gV();
                            c0sj.put(numValueOf, c16110gV);
                        }
                        if (!c16110gV.A01) {
                            ArrayList arrayList = c16110gV.A00;
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                c16110gV.A00 = arrayList;
                            }
                            arrayList.add(c16030gN);
                            c16030gN.A00++;
                        }
                        i2++;
                    } while (i2 < length);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        if (c16030gN.A00 == 0) {
            C18960nH.A0O(str2, "  Executing %d:%s", Integer.valueOf(i), str);
            ExecutorService executorService = this.A07;
            int iResolveName = A0J;
            if (iResolveName == -1) {
                iResolveName = ReqContextTypeResolver.resolveName("fb_app_initializer");
                A0J = iResolveName;
            }
            executorService.execute(C0w1.A01(c16030gN, str, iResolveName));
        }
    }

    public final void A02(C0MI c0mi) {
        RuntimeException runtimeException = new RuntimeException();
        runtimeException.fillInStackTrace();
        if (this.A08.getAndSet(true)) {
            C18960nH.A0H(this.A04, "Shutdown called twice", runtimeException);
            return;
        }
        String str = this.A04;
        C18960nH.A0I(str, "Shutting down, all work scheduled.", runtimeException);
        this.A0I = c0mi;
        AtomicInteger atomicInteger = this.A0A;
        if (atomicInteger.get() != 0) {
            C18960nH.A0F(str, AbstractC10760Rg.A0i("Shut down called with ", " pending tasks", atomicInteger.get()));
        } else {
            C18960nH.A0F(str, "Maybe shutting down due to no more pending tasks");
            this.A07.execute(new AbstractRunnableC16000gK() { // from class: X.0gW
                public static final String __redex_internal_original_name = "AppInitScheduler$shutdown$1";

                {
                    super(-1);
                }

                @Override // java.lang.Runnable
                public void run() {
                    C16130gX.A00(this.A00);
                }
            });
        }
    }

    public void A03(final String str, final Callable callable) {
        final String str2 = (String) this.A05.get();
        if (str2 == null) {
            C18960nH.A0F(this.A04, "Callables should only be scheduled from a running AppInit. Use another ExecutorService if you need to run async work outside an AppInit.");
        }
        C18960nH.A0O(this.A04, "  Executing async work for %s: %s", str2, str);
        C24750yX.A0C(this.A07.submit(new Callable() { // from class: X.0GI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AbstractC14480df.A01(AbstractC10760Rg.A0l(str, "(parent=AppInit_", str2, ')'));
                try {
                    return callable.call();
                } finally {
                    AbstractC14480df.A00();
                }
            }
        }));
    }

    public C16130gX(Context context, C14470de c14470de, ExecutorService executorService) {
        this.A07 = executorService;
        this.A02 = c14470de;
        this.A0E = context;
        C17890lF c17890lFA00 = C17890lF.A00();
        C24750yX.A0C(c17890lFA00);
        String strA0Z = c17890lFA00.A05() ? "AppInitScheduler" : AbstractC10760Rg.A0Z("AppInitScheduler/", c17890lFA00.A04());
        this.A03 = AbstractC10760Rg.A0Z(strA0Z, "|Run");
        this.A04 = AbstractC10760Rg.A0Z(strA0Z, "|Schedule");
    }
}
