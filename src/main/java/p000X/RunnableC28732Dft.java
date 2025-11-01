package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dft, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28732Dft implements Runnable {
    public static final String __redex_internal_original_name = "ThreadAuthenticationLauncher$getLockedStatus$1$onCompletion$1";
    public final /* synthetic */ C25784CCw A00;
    public final /* synthetic */ Function1 A01;

    @NeverInline
    public RunnableC28732Dft(C25784CCw c25784CCw, Function1 function1) {
        this.A00 = c25784CCw;
        this.A01 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C25784CCw c25784CCw = this.A00;
        this.A01.invoke(c25784CCw != null ? c25784CCw.mResultSet.getNullableInteger(0, 70) : null);
    }
}
