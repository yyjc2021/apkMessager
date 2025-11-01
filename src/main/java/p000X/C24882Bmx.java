package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Bmx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24882Bmx extends C1H4 {
    public C29X A00;
    public C29X A01;

    public C24882Bmx() {
        C29Y c29y = C29X.A02;
        C24750yX.A0G(c29y, 1);
        this.A00 = c29y;
        this.A01 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return new C24883Bmy(C2H5.A0W(c479229a.A06, null, this.A01), this.A00);
    }
}
