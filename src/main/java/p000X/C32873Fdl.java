package p000X;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.Fdl */
/* loaded from: classes7.dex */
public final class C32873Fdl {
    public C1Ae A00;
    public C273418w A01;

    public final C48402Bh A00(long j) {
        ListenableFuture listenableFutureA08;
        AbstractC93754aD.A14((Context) AbstractC93744aC.A0f(this.A00, 66026));
        if (((C27U) C272118f.A01(16750)).A04()) {
            listenableFutureA08 = AbstractC76803hP.A0E(true);
        } else {
            SettableFuture settableFutureA0f = C18N.A0f();
            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC165627oS.A12((Context) AbstractC93744aC.A0f(this.A00, 66026), 65619)), new EGR(settableFutureA0f, 23), AnonymousClass000.A00(63));
            c28301DrA0N.Cm1();
            ((C1Z9) C272118f.A01(16644)).A09();
            listenableFutureA08 = C1E6.A08(settableFutureA0f, AbstractC93754aD.A0z(this.A01), TimeUnit.MILLISECONDS, j);
            C273418w.A0J(this.A01, new H8D(c28301DrA0N, 11), listenableFutureA08);
            C24750yX.A0F(listenableFutureA08);
        }
        return AbstractRunnableC48392Bg.A00(C35916H7g.A00, listenableFutureA08, TimeoutException.class, C1E5.A01);
    }
}
