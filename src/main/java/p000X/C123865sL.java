package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C123865sL implements InterfaceC161667hU {
    public final /* synthetic */ String A00;
    public final /* synthetic */ Executor A01;
    public final /* synthetic */ Function0 A02;

    public /* synthetic */ C123865sL(String str, Executor executor, Function0 function0) {
        this.A01 = executor;
        this.A00 = str;
        this.A02 = function0;
    }

    @Override // p000X.InterfaceC161667hU
    public final Object AAT(final C102984rc c102984rc) {
        Executor executor = this.A01;
        String str = this.A00;
        final Function0 function0 = this.A02;
        C24750yX.A0G(c102984rc, 3);
        final AtomicBoolean atomicBooleanA10 = AbstractC93744aC.A10();
        Runnable runnable = new Runnable() { // from class: X.5sM
            public static final String __redex_internal_original_name = "ListenableFutureKt$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                atomicBooleanA10.set(true);
            }
        };
        C5KV c5kv = C5KV.A01;
        C0I5 c0i5 = c102984rc.A01;
        if (c0i5 != null) {
            c0i5.addListener(runnable, c5kv);
        }
        executor.execute(new Runnable() { // from class: X.5sN
            public static final String __redex_internal_original_name = "ListenableFutureKt$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                AtomicBoolean atomicBoolean = atomicBooleanA10;
                C102984rc c102984rc2 = c102984rc;
                Function0 function02 = function0;
                if (atomicBoolean.get()) {
                    return;
                }
                try {
                    c102984rc2.A00(function02.invoke());
                } catch (Throwable th) {
                    c102984rc2.A01(th);
                }
            }
        });
        return str;
    }
}
