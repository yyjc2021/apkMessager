package p000X;

import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lwl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46325Lwl extends MWY {

    /* renamed from: $t */
    public final int f2774$t;
    public final Object A00;
    public final Object A01;

    public C46325Lwl(InterfaceC50567OZc interfaceC50567OZc, Object obj, Object obj2, int i) {
        this.f2774$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        Preconditions.checkNotNull(interfaceC50567OZc);
        super.A00 = interfaceC50567OZc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
