package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.OBc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50064OBc implements Runnable {
    public static final String __redex_internal_original_name = "MsysBannerDataSource$subscribeBanner$1$1";
    public final /* synthetic */ C6YA A00;
    public final /* synthetic */ Function1 A01;

    public RunnableC50064OBc(C6YA c6ya, Function1 function1) {
        this.A01 = function1;
        this.A00 = c6ya;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.invoke(this.A00);
    }
}
