package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.MZt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46997MZt {
    public static final Object A00(ListenableFuture listenableFuture, InterfaceC09350Kg interfaceC09350Kg) {
        try {
            if (listenableFuture.isDone()) {
                return C0St.A01(listenableFuture);
            }
            C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
            O6R o6r = new O6R();
            o6r.A00 = listenableFuture;
            o6r.A01 = c42811uKA0u;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            listenableFuture.addListener(o6r, EnumC11080Su.A01);
            c42811uKA0u.BUr(new U3P(listenableFuture, 42));
            return c42811uKA0u.A0F();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            C24750yX.A0F(cause);
            throw cause;
        }
    }
}
