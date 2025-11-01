package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Dee, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28655Dee implements Runnable {
    public static final String __redex_internal_original_name = "TransparentNavigationOverlay$startLongPressTimer$runnable$1";
    public final /* synthetic */ C26170CVs A00;

    public RunnableC28655Dee(C26170CVs c26170CVs) {
        this.A00 = c26170CVs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C26170CVs c26170CVs = this.A00;
        c26170CVs.A08 = true;
        Function0 function0 = c26170CVs.A05;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
