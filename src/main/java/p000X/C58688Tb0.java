package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Tb0, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58688Tb0 implements InterfaceC60153UAx {
    public S7F A00;

    private final long A00() {
        S7F s7fA01 = A01(this.A00);
        return C58570TUn.A01(A02(s7fA01.A04, 0L), this.A00.A05.A0g(s7fA01.A05, 0L));
    }

    public static final S7F A01(S7F s7f) {
        C58734Tbl c58734Tbl = s7f.A05.A0K;
        while (true) {
            C58734Tbl c58734TblA0F = c58734Tbl.A0F();
            C58734Tbl c58734Tbl2 = null;
            if (c58734TblA0F == null || c58734TblA0F.A0D == null) {
                break;
            }
            C58734Tbl c58734TblA0F2 = c58734Tbl.A0F();
            if (c58734TblA0F2 != null) {
                c58734Tbl2 = c58734TblA0F2.A0D;
            }
            C24750yX.A0F(c58734Tbl2);
            C58734Tbl c58734TblA0F3 = c58734Tbl.A0F();
            C24750yX.A0F(c58734TblA0F3);
            c58734Tbl = c58734TblA0F3.A0D;
            C24750yX.A0F(c58734Tbl);
        }
        S7F s7fA0j = c58734Tbl.A0a.A09.A0j();
        C24750yX.A0F(s7fA0j);
        return s7fA0j;
    }

    public long A02(InterfaceC60153UAx interfaceC60153UAx, long j) {
        if (!(interfaceC60153UAx instanceof C58688Tb0)) {
            S7F s7fA01 = A01(this.A00);
            long jA01 = C58570TUn.A01(A02(s7fA01.A04, j), (KeyPairVersion.UINT32MAX & AbstractC56224RyX.A0H((int) (s7fA01.A00 & KeyPairVersion.UINT32MAX))) | (AbstractC56224RyX.A0H((int) (r6 >> 32)) << 32));
            S7C s7c = s7fA01.A05;
            if (!s7c.A0h().A09) {
                AbstractC58463THh.A01("LayoutCoordinate operations are only valid when isAttached is true");
                throw C0RU.createAndThrow();
            }
            s7c.A0K.A0Y.A01();
            S7C s7c2 = s7c.A08;
            if (s7c2 == null) {
                s7c2 = s7c;
            }
            return C58570TUn.A02(jA01, s7c2.A0g(interfaceC60153UAx, 0L));
        }
        S7F s7f = ((C58688Tb0) interfaceC60153UAx).A00;
        S7C s7c3 = s7f.A05;
        s7c3.A0K.A0Y.A01();
        S7F s7fA0j = this.A00.A05.A0k(s7c3).A0j();
        if (s7fA0j != null) {
            long jA00 = C58542TMw.A00(s7f.A0f(s7fA0j), AbstractC57428Sn7.A00(j));
            long jA0f = this.A00.A0f(s7fA0j);
            long jA0Q = AbstractC56225RyY.A0Q(((int) (jA00 >> 32)) - ((int) (jA0f >> 32)), ((int) (jA00 & KeyPairVersion.UINT32MAX)) - ((int) (jA0f & KeyPairVersion.UINT32MAX)));
            return AbstractC56226RyZ.A0S((int) (jA0Q >> 32), (int) (jA0Q & KeyPairVersion.UINT32MAX));
        }
        S7F s7fA012 = A01(s7f);
        long jA002 = C58542TMw.A00(C58542TMw.A00(s7f.A0f(s7fA012), s7fA012.A00), AbstractC57428Sn7.A00(j));
        S7F s7f2 = this.A00;
        S7F s7fA013 = A01(s7f2);
        long jA003 = C58542TMw.A00(s7f2.A0f(s7fA013), s7fA013.A00);
        long jA0Q2 = AbstractC56225RyY.A0Q(((int) (jA002 >> 32)) - ((int) (jA003 >> 32)), ((int) (jA002 & KeyPairVersion.UINT32MAX)) - ((int) (jA003 & KeyPairVersion.UINT32MAX)));
        long jA0T = AbstractC56226RyZ.A0T((int) (jA0Q2 >> 32), (int) (jA0Q2 & KeyPairVersion.UINT32MAX));
        S7C s7c4 = s7fA013.A05.A08;
        C24750yX.A0F(s7c4);
        S7C s7c5 = s7fA012.A05.A08;
        C24750yX.A0F(s7c5);
        return s7c4.A0g(s7c5, jA0T);
    }

    @Override // p000X.InterfaceC60153UAx
    public InterfaceC60153UAx B4U() {
        S7F s7fA0j;
        if (!BVT()) {
            AbstractC58463THh.A01("LayoutCoordinate operations are only valid when isAttached is true");
            throw C0RU.createAndThrow();
        }
        S7C s7c = this.A00.A05.A0K.A0a.A09.A08;
        if (s7c == null || (s7fA0j = s7c.A0j()) == null) {
            return null;
        }
        return s7fA0j.A04;
    }

    @Override // p000X.InterfaceC60153UAx
    public long BEH() {
        S7F s7f = this.A00;
        return AbstractC56224RyX.A0J(((TUX) s7f).A01, ((TUX) s7f).A00);
    }

    @Override // p000X.InterfaceC60153UAx
    public boolean BVT() {
        return this.A00.A05.A0h().A09;
    }

    @Override // p000X.InterfaceC60153UAx
    public TNO BeX(InterfaceC60153UAx interfaceC60153UAx, boolean z) {
        return this.A00.A05.BeX(interfaceC60153UAx, z);
    }

    @Override // p000X.InterfaceC60153UAx
    public long Bec(InterfaceC60153UAx interfaceC60153UAx, long j) {
        return A02(interfaceC60153UAx, j);
    }

    @Override // p000X.InterfaceC60153UAx
    public long Bef(long j) {
        return this.A00.A05.Bef(C58570TUn.A02(0L, A00()));
    }

    @Override // p000X.InterfaceC60153UAx
    public long Beg(long j) {
        return this.A00.A05.Beg(C58570TUn.A02(0L, A00()));
    }

    @Override // p000X.InterfaceC60153UAx
    public long Beh(long j) {
        return this.A00.A05.Beh(C58570TUn.A02(j, A00()));
    }
}
