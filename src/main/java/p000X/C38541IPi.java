package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IPi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38541IPi extends C1H4 {
    public final EnumC40077Izr A00;
    public final EnumC40077Izr A01;
    public final EnumC40078Izs A02;
    public final EnumC40080Izu A03;
    public final S2E A04;
    public final C29X A05;

    public C38541IPi(EnumC40077Izr enumC40077Izr, EnumC40077Izr enumC40077Izr2, EnumC40078Izs enumC40078Izs, EnumC40080Izu enumC40080Izu, S2E s2e, C29X c29x) {
        AbstractC22363AkO.A1U(enumC40077Izr, enumC40080Izu, enumC40078Izs, s2e);
        this.A00 = enumC40077Izr;
        this.A03 = enumC40080Izu;
        this.A02 = enumC40078Izs;
        this.A04 = s2e;
        this.A01 = enumC40077Izr2;
        this.A05 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC40077Izr enumC40077Izr = this.A00;
        EnumC40080Izu enumC40080Izu = this.A03;
        EnumC40078Izs enumC40078Izs = this.A02;
        S2E s2e = this.A04;
        EnumC40077Izr enumC40077Izr2 = this.A01;
        AbstractC22363AkO.A1U(enumC40077Izr, enumC40080Izu, enumC40078Izs, s2e);
        KKX kkx = new KKX();
        kkx.A00 = enumC40077Izr;
        kkx.A03 = enumC40080Izu;
        kkx.A02 = enumC40078Izs;
        kkx.A04 = s2e;
        kkx.A01 = enumC40077Izr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29X c29x = this.A05;
        if (c29x == null) {
            c29x = C29X.A02;
        }
        C38412IKj c38412IKj = new C38412IKj();
        c38412IKj.A01 = kkx;
        c38412IKj.A00 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38412IKj;
    }
}
