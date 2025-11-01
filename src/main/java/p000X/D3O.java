package p000X;

import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D3O {
    public int A00;
    public ImmutableList A01;
    public Integer A02;
    public String A03;
    public Throwable A04;

    public static Throwable A00(D3O d3o) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C28973Djr c28973Djr = new C28973Djr(null);
        c28973Djr.mIpcException = d3o;
        Throwable th = d3o.A04;
        if (th != null) {
            A01(th, c28973Djr);
            return th;
        }
        String str = d3o.A03;
        if (str != null) {
            C28974Djs c28974Djs = new C28974Djs(str);
            c28974Djs.mIpcException = d3o;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A01(c28974Djs, c28973Djr);
            return c28974Djs;
        }
        C28974Djs c28974Djs2 = new C28974Djs(AbstractC10760Rg.A0V("Remote error code ", d3o.A00));
        c28974Djs2.mIpcException = d3o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01(c28974Djs2, c28973Djr);
        return c28974Djs2;
    }

    public static void A01(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        if (th.getClass() != th2.getClass()) {
            try {
                th.initCause(th2);
            } catch (IllegalStateException e) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, th2);
            }
        }
    }
}
