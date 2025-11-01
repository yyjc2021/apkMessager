package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Ez0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32102Ez0 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJ3 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EDp A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C32102Ez0() {
        super("FriendsTabTrendingChannelsSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        EJ3 ej3 = this.A01;
        EDp eDp = this.A02;
        boolean zA1a = AbstractC22361AkM.A1a(c44101wk, fbUserSession, migColorScheme);
        C18O.A1M(ej3, 3, eDp);
        if (C18N.A1X(C1CO.A08(), 36319269953223850L)) {
            String strA0P = c44101wk.A0P(2132020045);
            String strA0P2 = c44101wk.A0P(2132020046);
            list = ej3.A02.A00;
            c1gbA2N = new C25111Bqe(fbUserSession, migColorScheme, strA0P, strA0P2, "", new L8D(26, eDp, c44101wk, fbUserSession), new C22450Alq(eDp, 30), C18O.A1T((list.size() > AbstractC50342Jp.A00(fbUserSession) ? 1 : (list.size() == AbstractC50342Jp.A00(fbUserSession) ? 0 : -1))));
        } else {
            C113425Ts c113425TsA05 = C113415Tr.A05(c44101wk);
            c113425TsA05.A2S(c44101wk.A0P(2132020045));
            c113425TsA05.A2R(migColorScheme);
            list = ej3.A02.A00;
            if (list.size() > AbstractC50342Jp.A00(fbUserSession)) {
                C29Y c29y = C29X.A02;
                AbstractC22360AkL.A1D(c113425TsA05, null, C0RG.A00, new C22403Al3(3, fbUserSession, c44101wk));
                c113425TsA05.A2P(2132020046);
                C113415Tr c113415Tr = c113425TsA05.A01;
                c113415Tr.A08 = zA1a;
                c113415Tr.A01 = new ViewOnClickListenerC34508Gag(c44101wk, fbUserSession, zA1a ? 1 : 0);
            }
            c1gbA2N = c113425TsA05.A2N();
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        if (c1gbA2N == null) {
            C24750yX.A0O("header");
            throw C0RU.createAndThrow();
        }
        c51502PvA00.A05(c1gbA2N);
        c45131yYA0W.A00(c51502PvA00);
        C32107Ez5 c32107Ez5 = new C32107Ez5();
        c32107Ez5.A00 = fbUserSession;
        c32107Ez5.A02 = migColorScheme;
        c32107Ez5.A01 = ej3.A00;
        c32107Ez5.A03 = AbstractC12100Xa.A0p(list, (int) AbstractC50342Jp.A00(fbUserSession));
        C45141yZ c45141yZ = c45131yYA0W.A00;
        c45141yZ.A00.add(c32107Ez5);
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
                C32102Ez0 c32102Ez0 = (C32102Ez0) abstractC874845h;
                EDp eDp = this.A02;
                EDp eDp2 = c32102Ez0.A02;
                if (eDp == null) {
                    if (eDp2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c32102Ez0.A03;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32102Ez0.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                EJ3 ej3 = this.A01;
                EJ3 ej32 = c32102Ez0.A01;
                if (ej3 != null) {
                    if (!ej3.equals(ej32)) {
                        return false;
                    }
                } else if (ej32 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
