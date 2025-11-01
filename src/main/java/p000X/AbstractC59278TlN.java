package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TlN */
/* loaded from: classes11.dex */
public abstract class AbstractC59278TlN implements InterfaceC60127U9r {
    public U8Z A00;
    public boolean A01;
    public boolean A02;

    public TC9 A00() {
        TmQ tmQ;
        int i;
        if (this instanceof SOZ) {
            C59334TmW c59334TmW = new C59334TmW(this, 2);
            tmQ = new TmQ();
            tmQ.A01 = c59334TmW;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            i = 7;
        } else if (this instanceof SOY) {
            C59334TmW c59334TmW2 = new C59334TmW(this, 1);
            tmQ = new TmQ();
            tmQ.A01 = c59334TmW2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            i = 4;
        } else if (this instanceof SOX) {
            tmQ = new TmQ(SO0.class);
            i = 3;
        } else {
            tmQ = new TmQ(C56646SNd.class);
            i = 1;
        }
        return new TC9(new C56273RzP(this, i), tmQ);
    }

    @Override // p000X.InterfaceC60127U9r
    public final TGY BlQ(Object obj) {
        if (this.A01) {
            return new TGY(true, null);
        }
        U8Z u8z = this.A00;
        TC9 tc9A00 = u8z == null ? A00() : u8z.AIH(obj);
        U8Z u8z2 = tc9A00.A00;
        if (u8z2 != Tm2.A00) {
            this.A00 = u8z2;
            return new TGY(false, tc9A00.A01);
        }
        if (!this.A02) {
            return Csl();
        }
        this.A01 = true;
        this.A00 = null;
        return new TGY(true, null);
    }

    @Override // p000X.InterfaceC60127U9r
    public final TGY Csl() {
        if (this.A02) {
            this.A01 = true;
        } else {
            this.A02 = true;
            this.A00 = new Tm0(this);
        }
        return BlQ(null);
    }
}
