package p000X;

import androidx.lifecycle.Lifecycle;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.FjY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33076FjY {
    public static final ListenableFuture A00(Lifecycle lifecycle, ListenableFuture listenableFuture) {
        if (lifecycle.equals(C2BG.A00)) {
            return listenableFuture;
        }
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return C1E6.A06();
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        H89 h89 = new H89();
        h89.A00 = listenableFuture;
        h89.A01 = settableFutureA0f;
        lifecycle.addObserver(new C34556GbT(h89));
        C1E6.A0E(h89, listenableFuture, C26G.A01);
        return settableFutureA0f;
    }
}
