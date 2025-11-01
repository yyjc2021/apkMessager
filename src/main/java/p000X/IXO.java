package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IXO extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C124755u4 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C41717JmN A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EB9 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public NH0 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C41724JmU A05;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public IXO() {
        super("InstantGameArcadeScrollSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        C41724JmU c41724JmU = this.A05;
        NH0 nh0 = this.A04;
        List list = this.A06;
        C124755u4 c124755u4 = this.A01;
        boolean z = this.A07;
        EB9 eb9 = this.A03;
        C41717JmN c41717JmN = this.A02;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(fbUserSession, c41724JmU, nh0);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C48215Mw4 c48215Mw4 = nh0.A09;
        N36 n36 = nh0.A0B;
        if (c48215Mw4 == null || n36 == null) {
            return null;
        }
        if (!z || eb9 == null) {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c44101wk.A0C);
            C25294Btv c25294Btv = new C25294Btv();
            IIX iix = new IIX(c25294Btv, c44101wk, 0, 0);
            String[] strArr = {"fbUserSession"};
            iix.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(1);
            iix.A02 = bitSetA1D;
            iix.A01 = c25294Btv;
            iix.A00 = c44101wk;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25294Btv.A00 = fbUserSessionA0N;
            bitSetA1D.set(0);
            c25294Btv.A01 = c124755u4;
            AbstractC88894Cm.A05(bitSetA1D, strArr, 1);
            iix.A0D();
            c51502PvA00.A05(iix.A01);
            c45131yYA0W.A00(c51502PvA00);
            C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
            c51502PvA002.A05(new C24872Bmn());
            c45131yYA0W.A00(c51502PvA002);
            IXU ixu = new IXU();
            ixu.A00 = fbUserSession;
            ixu.A02 = list;
            ixu.A01 = c41724JmU;
            c45131yYA0W.A00.A00.add(ixu);
        } else {
            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
            C24300BdZ c24300BdZ = new C24300BdZ();
            c24300BdZ.A00 = fbUserSession;
            c24300BdZ.A02 = eb9;
            c24300BdZ.A01 = c41717JmN;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51502PvA003.A05(c24300BdZ);
            c45131yYA0W.A00(c51502PvA003);
        }
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXO ixo = (IXO) abstractC874845h;
                C41717JmN c41717JmN = this.A02;
                C41717JmN c41717JmN2 = ixo.A02;
                if (c41717JmN != null) {
                    if (c41717JmN.equals(c41717JmN2)) {
                    }
                } else if (c41717JmN2 != null) {
                    return false;
                }
                EB9 eb9 = this.A03;
                EB9 eb92 = ixo.A03;
                if (eb9 != null) {
                    if (!eb9.equals(eb92)) {
                        return false;
                    }
                } else if (eb92 != null) {
                    return false;
                }
                List list = this.A06;
                List list2 = ixo.A06;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                NH0 nh0 = this.A04;
                NH0 nh02 = ixo.A04;
                if (nh0 != null) {
                    if (!nh0.equals(nh02)) {
                        return false;
                    }
                } else if (nh02 != null) {
                    return false;
                }
                C41724JmU c41724JmU = this.A05;
                C41724JmU c41724JmU2 = ixo.A05;
                if (c41724JmU != null) {
                    if (!c41724JmU.equals(c41724JmU2)) {
                        return false;
                    }
                } else if (c41724JmU2 != null) {
                    return false;
                }
                if (this.A07 == ixo.A07) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = ixo.A00;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    C124755u4 c124755u4 = this.A01;
                    C124755u4 c124755u42 = ixo.A01;
                    if (c124755u4 != null) {
                        if (!c124755u4.equals(c124755u42)) {
                            return false;
                        }
                    } else if (c124755u42 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
