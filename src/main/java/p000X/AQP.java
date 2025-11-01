package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AQP implements Runnable {
    public static final String __redex_internal_original_name = "MultiCallActivityBinder$removeMultiCallFragment$2$1";
    public final /* synthetic */ Function0 A00;

    public AQP(Function0 function0) {
        this.A00 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.invoke();
        } catch (IllegalStateException unused) {
            C78333kU.A00.A03("MultiCallActivityBinder", "Failed to remove MultiCallFragment.");
        }
    }
}
