package p000X;

import android.view.View;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.AEg */
/* loaded from: classes5.dex */
public final class C21251AEg implements E8S {

    /* renamed from: $t */
    public final int f787$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C21251AEg(int i, Object obj, Object obj2, Object obj3) {
        this.f787$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.E8S
    public void C19(View view) {
        if (this.f787$t != 0) {
            C46139Lrt c46139Lrt = (C46139Lrt) this.A02;
            AbstractC165607oQ.A1O(((C2H4) this.A01).A00);
            C209749yV.A00(c46139Lrt.A01, c46139Lrt.A05, c46139Lrt.A00);
            ((C2JG) this.A00).A05(C21780AaH.A00);
            return;
        }
        C142566lf c142566lf = (C142566lf) this.A01;
        HeterogeneousMap heterogeneousMapA00 = c142566lf.A00();
        C9I9 c9i9 = (C9I9) heterogeneousMapA00.A00(C9I9.A02);
        ((InterfaceC22035AeX) this.A02).Br7(c9i9 != null ? c9i9.A00 : -1L);
        ((InterfaceC22212Ahp) this.A00).Br9(heterogeneousMapA00, c142566lf.A01);
    }
}
