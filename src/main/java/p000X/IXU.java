package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;

/* loaded from: classes8.dex */
public final class IXU extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C41724JmU A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A02;

    public IXU() {
        super("InstantGameArcadeCardsSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        HT4 ht4A0J;
        int i = c89744Gn.A01;
        if (i == 239195397) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            HT4 ht4 = (HT4) ((C2QO) obj).A01;
            C24750yX.A0G(ht4, 1);
            C2Q5 c2q5 = new C2Q5();
            HT4 ht42 = (HT4) ht4.A0T(I6J.class, 1796225757);
            return AbstractC22354AkF.A0d(C27831D8n.A00((ht42 == null || (ht4A0J = C18N.A0J(ht42, I6I.class, 3619493, -2031950737)) == null) ? null : AbstractC36438HSt.A0g(ht4A0J), c41681s6, null), c2q5);
        }
        if (i == 1965408848) {
            IXU ixu = (IXU) c89744Gn.A00.A01;
            FbUserSession fbUserSession = ixu.A00;
            C41724JmU c41724JmU = ixu.A01;
            C18P.A1I(fbUserSession, c41724JmU);
            NH0 nh0 = c41724JmU.A0F;
            C48215Mw4 c48215Mw4 = nh0.A09;
            if (c48215Mw4 == null) {
                C40906JXj c40906JXj = c41724JmU.A0I;
                if (c40906JXj != null) {
                    C37780HxL.A01(c40906JXj.A00, true);
                }
            } else if (!c41724JmU.A0K) {
                ECH.A0d(c41724JmU.A0C).A08(new C37819Hy1(c41724JmU, 14), "instant_game_arcade_fetch_query", new CallableC43213Kav(fbUserSession, c41724JmU, c48215Mw4.A0f, nh0.A0G));
                return null;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A02;
        C41724JmU c41724JmU = this.A01;
        AbstractC93754aD.A1L(c44101wk, c41724JmU);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(AnonymousClass001.A0v(list));
        c2q1A00.A05(AbstractC90174Ip.A0E(c44101wk, IXU.class, "InstantGameArcadeCardsSection", 239195397));
        c45131yYA0W.A00(c2q1A00);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        c51502PvA00.A05(c41724JmU.A0K ? AbstractC22352AkD.A0P() : C27831D8n.A00(null, c44101wk, AbstractC90174Ip.A0D(c44101wk, IXU.class, "InstantGameArcadeCardsSection", 1965408848)));
        c45131yYA0W.A00(c51502PvA00);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        c51502PvA002.A05(c41724JmU.A0K ? AbstractC22352AkD.A0P() : C27831D8n.A00(null, c44101wk, null));
        c45131yYA0W.A00(c51502PvA002);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXU ixu = (IXU) abstractC874845h;
                List list = this.A02;
                List list2 = ixu.A02;
                if (list == null) {
                    if (list2 != null) {
                        return false;
                    }
                }
                C41724JmU c41724JmU = this.A01;
                C41724JmU c41724JmU2 = ixu.A01;
                if (c41724JmU != null) {
                    if (!c41724JmU.equals(c41724JmU2)) {
                        return false;
                    }
                } else if (c41724JmU2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ixu.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
