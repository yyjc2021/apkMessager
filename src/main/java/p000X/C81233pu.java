package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.3pu */
/* loaded from: classes3.dex */
public final class C81233pu {
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public C81233pu() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A03 = new C27801Bb(contextA00, 65619);
        this.A02 = new C271818c(65727);
        this.A01 = new C271818c(65750);
    }

    public C91754Qd A00(C4ZI c4zi, String str) {
        C49Y c49y = (C49Y) this.A03.get();
        C0Js c0Js = (C0Js) this.A01.get();
        C0NH c0nh = (C0NH) this.A02.get();
        C91754Qd c91754Qd = new C91754Qd(c49y, null, c0Js, null, str);
        c91754Qd.A00 = c0nh;
        c91754Qd.A01 = c4zi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c91754Qd;
    }

    public FAq A01(C0NH c0nh, HQL hql, C81243pv c81243pv, String str) {
        FAq fAq = new FAq((C49Y) this.A03.get(), c0nh, (C0Js) this.A01.get(), c81243pv, str);
        fAq.A00 = hql;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fAq;
    }

    public FAq A02(HQL hql, String str) {
        FAq fAq = new FAq((C49Y) this.A03.get(), null, (C0Js) this.A01.get(), null, str);
        fAq.A00 = hql;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fAq;
    }
}
