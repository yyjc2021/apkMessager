package p000X;

import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Cwy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27541Cwy {
    public final Handler A00;
    public final Runnable A01;
    public final AtomicReference A02;
    public final Function1 A03;
    public final long A04;

    @NeverInline
    public C27541Cwy(Handler handler, Function1 function1, long j) {
        C24750yX.A0G(handler, 1);
        this.A00 = handler;
        this.A04 = j;
        this.A03 = function1;
        this.A02 = new AtomicReference();
        this.A01 = new RunnableC28569Dcx(this);
    }

    @NeverInline
    public final void A00(Object obj) {
        Handler handler = this.A00;
        Runnable runnable = this.A01;
        handler.removeCallbacks(runnable);
        this.A02.set(obj);
        long j = this.A04;
        if (j == 0) {
            handler.post(runnable);
        } else {
            handler.postDelayed(runnable, j);
        }
    }
}
