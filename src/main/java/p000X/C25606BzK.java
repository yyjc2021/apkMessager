package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25606BzK extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26078CQv A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35254Gon A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C25606BzK() {
        super("BusinessProfileHeaderUnitSection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C45131yY c45131yYA0W;
        C51502Pv c51502PvA00;
        C1GB c1gbA2N;
        C45131yY c45131yY;
        C479929i c479929iA0P;
        C51502Pv c51502PvA002;
        C45131yY c45131yYA0W2;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht42;
        HT4 ht43;
        int i = c89744Gn.A01;
        if (i == 1172696965) {
            C35254Gon c35254Gon = ((C25606BzK) c89744Gn.A00.A01).A03;
            C24750yX.A0G(c35254Gon, 1);
            c35254Gon.C13("click_on_empty");
        } else if (i == 1935729872) {
            JTJ jtj = (JTJ) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C44101wk c44101wk = (C44101wk) c1gf.A00;
            Object obj2 = jtj.A03;
            EnumC46569MFw enumC46569MFw = jtj.A01;
            C25606BzK c25606BzK = (C25606BzK) c4aq;
            FbUserSession fbUserSession = c25606BzK.A00;
            C35254Gon c35254Gon2 = c25606BzK.A03;
            C26078CQv c26078CQv = c25606BzK.A01;
            String str = c25606BzK.A04;
            MigColorScheme migColorScheme = c25606BzK.A02;
            boolean zA0Q = C24750yX.A0Q(0, c44101wk, fbUserSession);
            C24750yX.A0G(c35254Gon2, 2);
            AbstractC22361AkM.A0y(3, c26078CQv, str, migColorScheme);
            if (enumC46569MFw != null) {
                int iOrdinal = enumC46569MFw.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 3) {
                        C45131yY c45131yYA0W3 = AbstractC22352AkD.A0W();
                        c51502PvA00 = C2Pu.A00(c44101wk);
                        C2HE c2heA0o = AbstractC165607oQ.A0o(c44101wk, false);
                        c2heA0o.A2h(2132019557);
                        c2heA0o.A2p(migColorScheme);
                        c2heA0o.A2c();
                        c2heA0o.A2V();
                        c1gbA2N = c2heA0o.A2N();
                        c45131yY = c45131yYA0W3;
                    } else if (iOrdinal == zA0Q) {
                        C45131yY c45131yYA0W4 = AbstractC22352AkD.A0W();
                        c51502PvA00 = C2Pu.A00(c44101wk);
                        BZP bzpA05 = C25452Bwq.A05(c44101wk);
                        bzpA05.A2Q(fbUserSession);
                        bzpA05.A2R(migColorScheme);
                        c1gbA2N = bzpA05.A2N();
                        c45131yY = c45131yYA0W4;
                    } else {
                        if (iOrdinal != 2) {
                            throw AnonymousClass002.A05(enumC46569MFw, "Received invalid state: ", AnonymousClass001.A0k());
                        }
                        HT4 ht44 = (HT4) obj2;
                        if (ht44 == null || (ht4 = (HT4) ht44.A0U(C58462jc.class, -1434284125)) == null) {
                            c45131yYA0W2 = AbstractC22352AkD.A0W();
                            c51502PvA002 = C2Pu.A00(c44101wk);
                            c479929iA0P = AbstractC22352AkD.A0P();
                        } else {
                            C45131yY c45131yYA0W5 = AbstractC22352AkD.A0W();
                            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
                            C51762Ra c51762RaA05 = C2RZ.A05(c44101wk);
                            c51762RaA05.A2P(0);
                            c51762RaA05.A0T();
                            c51762RaA05.A1a(AbstractC90174Ip.A0D(c44101wk, C25606BzK.class, "BusinessProfileHeaderUnitSection", 1172696965));
                            c51762RaA05.A1A(C01882._name_removed__res_0x7f190039);
                            c51502PvA003.A05(c51762RaA05.A2N());
                            c45131yYA0W5.A00(c51502PvA003);
                            C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
                            HT4 ht45 = (HT4) ht44.A0U(C58462jc.class, -1434284125);
                            String strA0n = (ht45 == null || (ht43 = (HT4) ht45.A0P(C58462jc.class, 1769212736)) == null) ? null : ht43.A0n();
                            HT4 ht46 = (HT4) ht44.A0U(C58462jc.class, -1434284125);
                            String strA0n2 = (ht46 == null || (ht4A0J = C18N.A0J(ht46, C58462jc.class, 178851754, -131727489)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 106642994, 526717024)) == null || (ht42 = (HT4) ht4A0J2.A0R(C58462jc.class, 435423928)) == null) ? null : ht42.A0n();
                            String strA0l = ht4.A0l();
                            if (strA0l == null) {
                                strA0l = "";
                            }
                            String strA0t = ht4.A0t(338683180);
                            String str2 = strA0t != null ? strA0t : "";
                            C24756Bkv c24756Bkv = new C24756Bkv();
                            c24756Bkv.A00 = fbUserSession;
                            c24756Bkv.A08 = strA0n;
                            c24756Bkv.A05 = strA0n2;
                            c24756Bkv.A06 = strA0l;
                            c24756Bkv.A04 = str2;
                            c24756Bkv.A07 = str;
                            c24756Bkv.A03 = c35254Gon2;
                            c24756Bkv.A01 = c26078CQv;
                            c24756Bkv.A02 = migColorScheme;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c45131yYA0W2 = c45131yYA0W5;
                            c51502PvA002 = c51502PvA004;
                            c479929iA0P = c24756Bkv;
                        }
                        c51502PvA002.A05(c479929iA0P);
                        c45131yYA0W2.A00(c51502PvA002);
                        c45131yYA0W = c45131yYA0W2;
                    }
                    C24750yX.A0C(c1gbA2N);
                    C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                    c26uA01.A1N(C01882._name_removed__res_0x7f190039);
                    c26uA01.A0x(12.0f);
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                    anonymousClass273A01.A2V();
                    anonymousClass273A01.A1Q(AbstractC26294Cb3.A00(c44101wk, migColorScheme));
                    anonymousClass273A01.A1O(C01882._name_removed__res_0x7f190039);
                    AbstractC22355AkG.A1D(c26uA01, c1gbA2N, anonymousClass273A01);
                    c51502PvA00.A05(c26uA01.A00);
                    AbstractC22354AkF.A1P(c45131yY, c51502PvA00);
                    c45131yYA0W = c45131yY;
                }
                C45141yZ c45141yZ = c45131yYA0W.A00;
                C24750yX.A0C(c45141yZ);
                return c45141yZ;
            }
            ((C0NH) C272118f.A01(65727)).DBI("BusinessProfileHeaderUnitSectionSpec", "RenderSection FetchState is null");
            c45131yYA0W = AbstractC22352AkD.A0W();
            C45141yZ c45141yZ2 = c45131yYA0W.A00;
            C24750yX.A0C(c45141yZ2);
            return c45141yZ2;
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        AbstractC93764aE.A13(c44101wk, fbUserSession, str);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A01 = 86400L;
        c38742IXf.A05 = new C25641Bzt(str, 0);
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, C25606BzK.class, "BusinessProfileHeaderUnitSection");
        return AbstractC22356AkH.A0O(c45131yYA0W, c38742IXf);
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
                C25606BzK c25606BzK = (C25606BzK) abstractC874845h;
                C26078CQv c26078CQv = this.A01;
                C26078CQv c26078CQv2 = c25606BzK.A01;
                if (c26078CQv == null) {
                    if (c26078CQv2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25606BzK.A02;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C35254Gon c35254Gon = this.A03;
                C35254Gon c35254Gon2 = c25606BzK.A03;
                if (c35254Gon != null) {
                    if (!c35254Gon.equals(c35254Gon2)) {
                        return false;
                    }
                } else if (c35254Gon2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25606BzK.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                String str = this.A04;
                String str2 = c25606BzK.A04;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
