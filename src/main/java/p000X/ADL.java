package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ADL implements InterfaceC22110Afs {

    /* renamed from: $t */
    public final int f777$t;
    public final Object A00;

    public ADL(int i) {
        this.f777$t = i;
    }

    @Override // p000X.InterfaceC22110Afs
    public void Bnn() {
        C206099q4 c206099q4;
        int iA04;
        if (1 - this.f777$t == 0) {
            C197279Ra c197279Ra = (C197279Ra) this.A00;
            C189808wr c189808wr = (C189808wr) AbstractC29061Hl.A04(c197279Ra.A00, c197279Ra.A01, 68180);
            if (C8r3.A0T(c197279Ra)) {
                ADS ads = (ADS) C8r3.A0O(c197279Ra);
                c206099q4 = new C206099q4();
                C2N6.A06(ads);
                iA04 = ads.A01;
            } else {
                c206099q4 = new C206099q4();
                iA04 = AbstractC165617oR.A0D(c197279Ra.A02).A04(EnumC34131dQ.A3d);
            }
            c206099q4.A00 = iA04;
            if (c189808wr.A06.isEmpty()) {
                C189808wr.A00(c189808wr, AbstractC165637oT.A0k(c189808wr.A04));
            }
            int i = c189808wr.A00;
            ADS ads2 = new ADS();
            ads2.A00 = i;
            ads2.A01 = c206099q4.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c197279Ra.A0a(ads2);
        }
    }

    @Override // p000X.InterfaceC22110Afs
    public void CUG() {
        if (this.f777$t == 0) {
            C8Kt.A00((C8Kt) this.A00);
        }
    }

    public ADL(Object obj, int i) {
        this.f777$t = i;
        this.A00 = obj;
    }
}
