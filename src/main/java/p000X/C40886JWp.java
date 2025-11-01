package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.JWp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40886JWp {
    public int A00;
    public C42121sv A01;
    public C42121sv A02 = null;
    public C40917JXu A03 = new C40917JXu(null);

    @NeverInline
    public C40886JWp(int i) {
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public final void A00(InterfaceC90814Lr interfaceC90814Lr, long[] jArr) {
        if (jArr != null) {
            C42121sv c42121sv = this.A01;
            if (c42121sv == null) {
                C42121sv c42121sv2 = AbstractC42111su.A01;
                c42121sv = new C42121sv(6);
                this.A01 = c42121sv;
            }
            c42121sv.A0D(interfaceC90814Lr, jArr);
            for (long j : jArr) {
                this.A03.A00(j);
            }
        }
    }
}
