package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ez5 */
/* loaded from: classes7.dex */
public final class C32107Ez5 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E7F A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    public C32107Ez5() {
        super("TrendingChannelsListSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006a  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean z;
        int i = c89744Gn.A01;
        if (i != 239257522) {
            if (i == 851046848) {
                C82803sj c82803sj = (C82803sj) obj;
                C31737Erc c31737Erc = (C31737Erc) c82803sj.A01;
                C31737Erc c31737Erc2 = (C31737Erc) c82803sj.A00;
                C18P.A1I(c31737Erc, c31737Erc2);
                if (c31737Erc.A05 != c31737Erc2.A05 || c31737Erc.A0C != c31737Erc2.A0C || c31737Erc.A01 != c31737Erc2.A01 || !C24750yX.areEqual(c31737Erc.A07, c31737Erc2.A07) || !C24750yX.areEqual(c31737Erc.A09, c31737Erc2.A09)) {
                }
            } else {
                if (i != 947264300) {
                    return null;
                }
                C2QD c2qd = (C2QD) obj;
                C31737Erc c31737Erc3 = (C31737Erc) c2qd.A01;
                C31737Erc c31737Erc4 = (C31737Erc) c2qd.A00;
                C18P.A1I(c31737Erc3, c31737Erc4);
                z = c31737Erc3.A05 == c31737Erc4.A05;
            }
            return Boolean.valueOf(z);
        }
        C2QO c2qo = (C2QO) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C31737Erc c31737Erc5 = (C31737Erc) c2qo.A01;
        int i2 = c2qo.A00;
        C32107Ez5 c32107Ez5 = (C32107Ez5) c4aq;
        FbUserSession fbUserSession = c32107Ez5.A00;
        MigColorScheme migColorScheme = c32107Ez5.A02;
        E7F e7f = c32107Ez5.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, e7f, c31737Erc5);
        GRX grx = (GRX) C1C7.A02(null, fbUserSession, 99908);
        if (grx != null) {
            synchronized (grx) {
                long j = c31737Erc5.A04;
                long j2 = c31737Erc5.A05;
                boolean z2 = c31737Erc5.A0C;
                long j3 = c31737Erc5.A06;
                C31730ErV c31730ErV = new C31730ErV();
                c31730ErV.A00 = i2;
                c31730ErV.A02 = j;
                c31730ErV.A03 = j2;
                c31730ErV.A04 = z2;
                c31730ErV.A01 = j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                grx.A02.A0D(j2, c31730ErV);
            }
        }
        return AbstractC22354AkF.A0d(((C32919Feo) AbstractC165607oQ.A13(c41681s6.A0C, 98838)).A00(fbUserSession, c41681s6, e7f, c31737Erc5, migColorScheme, null, i2), new C2Q5());
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A03;
        C24750yX.A0I(c44101wk, list);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(list);
        c2q1A00.A05(AbstractC90174Ip.A0C(c44101wk, C32107Ez5.class, "TrendingChannelsListSection"));
        return AbstractC22356AkH.A0O(c45131yYA0W, c2q1A00.A01());
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L49;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32107Ez5 c32107Ez5 = (C32107Ez5) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c32107Ez5.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32107Ez5.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                E7F e7f = this.A01;
                E7F e7f2 = c32107Ez5.A01;
                if (e7f != null) {
                    if (!e7f.equals(e7f2)) {
                        return false;
                    }
                } else if (e7f2 != null) {
                    return false;
                }
                List list = this.A03;
                List list2 = c32107Ez5.A03;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
