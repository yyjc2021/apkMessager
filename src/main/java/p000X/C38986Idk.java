package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Idk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38986Idk extends C50372Jt {
    public int A00;
    public C42121sv A01;
    public long[] A02;

    public final C40886JWp A00() {
        int i = this.A00;
        long[] jArr = this.A02;
        C42121sv c42121sv = this.A01;
        C40886JWp c40886JWp = new C40886JWp();
        c40886JWp.A00 = i;
        c40886JWp.A02 = c42121sv;
        c40886JWp.A03 = new C40917JXu(jArr);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40886JWp;
    }
}
