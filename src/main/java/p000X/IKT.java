package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKT extends C1H4 {
    public SY2 A00;
    public String A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        SY2 sy2 = this.A00;
        C24750yX.A0G(sy2, 1);
        J1r j1r = new J1r();
        j1r.A00 = sy2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JWT jwt = new JWT(this.A01, null, C0RG.A00);
        IKX ikx = new IKX();
        ikx.A00 = j1r;
        ikx.A01 = jwt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ikx;
    }
}
