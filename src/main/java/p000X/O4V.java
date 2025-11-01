package p000X;

import com.google.common.base.Function;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class O4V implements C4LW {
    public Function A00;
    public AtomicReference A01;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        MX4 mx4A01;
        OVF ovf = (OVF) this.A01.getAndSet(null);
        if (ovf != null) {
            try {
                mx4A01 = N6Z.A01((Throwable) this.A00.apply(th));
            } catch (Exception e) {
                mx4A01 = N6Z.A01(e);
            } catch (Throwable th2) {
                ovf.CcJ(N6Z.A01(th));
                throw th2;
            }
            ovf.CcJ(mx4A01);
        }
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        OVF ovf = (OVF) this.A01.getAndSet(null);
        if (ovf != null) {
            ovf.CcJ(obj != null ? N6Z.A00(obj) : N6Z.A01(AnonymousClass001.A0P("Result is null on onSuccess")));
        }
    }
}
