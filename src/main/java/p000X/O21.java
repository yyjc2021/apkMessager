package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class O21 implements OVF {

    /* renamed from: $t */
    public final int f2980$t;
    public final Object A00;
    public final Object A01;

    public O21(Object obj, Object obj2, int i) {
        this.f2980$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.OVF
    public final void CcJ(Object obj) {
        switch (this.f2980$t) {
            case 0:
                C48398N2q c48398N2q = (C48398N2q) this.A00;
                C24750yX.A0K(c48398N2q, "null cannot be cast to non-null type com.fbpay.util.observable.FBPayObservableMediator.MediatorEntry<kotlin.Any?, T of com.fbpay.util.observable.FBPayObservableMediator>");
                AbstractC49868O1u abstractC49868O1u = (AbstractC49868O1u) this.A01;
                abstractC49868O1u.A00.notifyObservers(c48398N2q.A01.invoke(obj));
                break;
            case 1:
                OVF ovf = (OVF) this.A00;
                if (ovf != null) {
                    ovf.CcJ(((Function1) this.A01).invoke(obj));
                    break;
                }
                break;
        }
    }
}
