package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5Kb */
/* loaded from: classes4.dex */
public final /* synthetic */ class C111345Kb implements InterfaceC161667hU {
    public final /* synthetic */ Executor A00;
    public final /* synthetic */ Function0 A01;

    public /* synthetic */ C111345Kb(Executor executor, Function0 function0) {
        this.A00 = executor;
        this.A01 = function0;
    }

    @Override // p000X.InterfaceC161667hU
    public final Object AAT(final C102984rc c102984rc) {
        Executor executor = this.A00;
        final Function0 function0 = this.A01;
        C24750yX.A0G(c102984rc, 2);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Runnable runnable = new Runnable() { // from class: X.5Kc
            public static final String __redex_internal_original_name = "WorkerKt$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                atomicBoolean.set(true);
            }
        };
        C5KV c5kv = C5KV.A01;
        C0I5 c0i5 = c102984rc.A01;
        if (c0i5 != null) {
            c0i5.addListener(runnable, c5kv);
        }
        executor.execute(new Runnable() { // from class: X.5Kd
            public static final String __redex_internal_original_name = "WorkerKt$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                C102984rc c102984rc2 = c102984rc;
                Function0 function02 = function0;
                if (atomicBoolean2.get()) {
                    return;
                }
                try {
                    c102984rc2.A00(function02.invoke());
                } catch (Throwable th) {
                    c102984rc2.A01(th);
                }
            }
        });
        return C0Es.A00;
    }
}
