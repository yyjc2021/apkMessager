package p000X;

import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lwm */
/* loaded from: classes9.dex */
public final class C46326Lwm extends MWY {

    /* renamed from: $t */
    public final int f2775$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C46326Lwm(InterfaceC50567OZc interfaceC50567OZc, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f2775$t = i;
        this.A00 = obj4;
        this.A03 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
        Preconditions.checkNotNull(interfaceC50567OZc);
        super.A00 = interfaceC50567OZc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
