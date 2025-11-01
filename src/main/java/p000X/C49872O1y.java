package p000X;

import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.O1y */
/* loaded from: classes9.dex */
public final class C49872O1y implements OXD {
    public static final Function A03 = new O44(11);
    public final ListenableFuture A00;
    public final Function A01;
    public final Map A02 = AbstractC44812L6r.A1D();

    public C49872O1y(Function function, ListenableFuture listenableFuture) {
        this.A00 = listenableFuture;
        this.A01 = function;
    }

    public static C49872O1y A00(C0TY c0ty, ListenableFuture listenableFuture) {
        C49872O1y c49872O1y = new C49872O1y(A03, listenableFuture);
        if (c0ty != null) {
            c0ty.A01(new C48870NcR(c49872O1y));
        }
        return c49872O1y;
    }

    @Override // p000X.OXD
    public void A6q(OVF ovf) {
        Function function = this.A01;
        O4V o4v = new O4V();
        o4v.A01 = new AtomicReference(ovf);
        o4v.A00 = function;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02.put(ovf, o4v);
        C1E6.A0D(o4v, this.A00);
    }

    @Override // p000X.OXD
    public void ANd(OVF ovf) {
        O4V o4v = (O4V) this.A02.remove(ovf);
        if (o4v != null) {
            o4v.A01.set(null);
        }
    }
}
