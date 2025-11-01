package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ez6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32108Ez6 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HMX A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    public C32108Ez6() {
        super("TrendingCommunitiesListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 239257522) {
            return null;
        }
        C2QO c2qo = (C2QO) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C31734ErZ c31734ErZ = (C31734ErZ) c2qo.A01;
        int i = c2qo.A00;
        C32108Ez6 c32108Ez6 = (C32108Ez6) c4aq;
        FbUserSession fbUserSession = c32108Ez6.A00;
        MigColorScheme migColorScheme = c32108Ez6.A02;
        HMX hmx = c32108Ez6.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, hmx, c31734ErZ);
        GRX grx = (GRX) C1C7.A02(null, fbUserSession, 99908);
        synchronized (grx) {
            long j = c31734ErZ.A01;
            long j2 = c31734ErZ.A02;
            boolean z = c31734ErZ.A06;
            C31729ErU c31729ErU = new C31729ErU();
            c31729ErU.A00 = i;
            c31729ErU.A01 = j;
            c31729ErU.A02 = j2;
            c31729ErU.A03 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            grx.A00.A0D(j, c31729ErU);
        }
        G6G g6g = (G6G) AbstractC272018e.A05(98839);
        return AbstractC22354AkF.A0d(g6g.A00(fbUserSession, c41681s6, hmx, c31734ErZ, migColorScheme, null, i), new C2Q5());
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A03;
        C24750yX.A0I(c44101wk, list);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(list);
        c2q1A00.A05(AbstractC90174Ip.A0C(c44101wk, C32108Ez6.class, "TrendingCommunitiesListSection"));
        return AbstractC22356AkH.A0O(c45131yYA0W, c2q1A00.A01());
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
                C32108Ez6 c32108Ez6 = (C32108Ez6) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c32108Ez6.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32108Ez6.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                HMX hmx = this.A01;
                HMX hmx2 = c32108Ez6.A01;
                if (hmx != null) {
                    if (!hmx.equals(hmx2)) {
                        return false;
                    }
                } else if (hmx2 != null) {
                    return false;
                }
                List list = this.A03;
                List list2 = c32108Ez6.A03;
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
