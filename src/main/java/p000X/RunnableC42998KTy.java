package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.KTy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42998KTy implements Runnable {
    public static final String __redex_internal_original_name = "MetaAiBottomSheetContainerHolder$UnifiedWindowInsetsListener$onEnd$1";
    public final /* synthetic */ KP3 A00;

    public RunnableC42998KTy(KP3 kp3) {
        this.A00 = kp3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function0 function0 = this.A00.A04;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
