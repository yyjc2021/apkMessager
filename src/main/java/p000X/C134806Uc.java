package p000X;

import com.google.common.collect.MapMakerInternalMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.6Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134806Uc {
    public static final ThreadLocal A04 = new ThreadLocal() { // from class: X.6Ud
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new AtomicInteger(0);
        }
    };
    public final C0Js A00;
    public final AnonymousClass469 A01;
    public final Map A02;
    public final ConcurrentMap A03;

    public C134806Uc() {
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        C24750yX.A0G(executorService, 1);
        C24750yX.A0G(c0Js, 2);
        this.A00 = c0Js;
        AnonymousClass469 anonymousClass469ListeningDecorator = MoreExecutors.listeningDecorator(executorService);
        C24750yX.A0C(anonymousClass469ListeningDecorator);
        this.A01 = anonymousClass469ListeningDecorator;
        this.A02 = new HashMap();
        C41431rY c41431rY = new C41431rY();
        c41431rY.A02(MapMakerInternalMap.Strength.A01);
        this.A03 = c41431rY.A00();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.6Uc) */
    public static final synchronized void A00(C1521479w c1521479w, C134806Uc c134806Uc) {
        synchronized (c134806Uc) {
            if (c1521479w.A00 == null) {
                Object obj = A04.get();
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                atomicInteger.incrementAndGet();
                try {
                    Queue queue = c1521479w.A02;
                    if (queue.isEmpty()) {
                        c134806Uc.A02.remove(c1521479w.A01);
                    } else {
                        Executor executor = atomicInteger.get() > 2 ? c134806Uc.A01 : C1E5.A01;
                        Object objRemove = queue.remove();
                        if (objRemove == null) {
                            throw AnonymousClass001.A0O();
                        }
                        L9Z l9z = (L9Z) objRemove;
                        ListenableFuture listenableFutureSubmit = c134806Uc.A01.submit(l9z);
                        c1521479w.A00 = listenableFutureSubmit;
                        if (listenableFutureSubmit != null) {
                            listenableFutureSubmit.addListener(new RunnableC44862L9a(l9z, c1521479w, c134806Uc), executor);
                        }
                    }
                    atomicInteger.decrementAndGet();
                } catch (Throwable th) {
                    atomicInteger.decrementAndGet();
                }
            }
        }
    }
}
