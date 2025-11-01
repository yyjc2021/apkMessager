package p000X;

import androidx.lifecycle.Lifecycle;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.FjX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33075FjX {
    public static final void A00(Lifecycle lifecycle, U9U u9u, ListenableFuture listenableFuture) {
        C24750yX.A0I(lifecycle, listenableFuture);
        C59391TnY c59391TnY = new C59391TnY();
        c59391TnY.A00 = lifecycle;
        c59391TnY.A01 = u9u;
        lifecycle.addObserver(new C34555GbS(c59391TnY));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1E6.A0E(c59391TnY, listenableFuture, C26G.A01);
    }
}
