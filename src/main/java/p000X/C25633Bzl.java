package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25633Bzl extends AbstractC874845h {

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

    public C25633Bzl() {
        super("BusinessProfileInformationUnitSection");
    }

    public static final CTD A00(Integer num, String str, int i) {
        C18P.A1J(str, num);
        CTD ctd = new CTD();
        ctd.A02 = str;
        ctd.A00 = i;
        ctd.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ctd;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C45131yY c45131yYA0W;
        String strA0l;
        String strA0k;
        String string;
        String strA0k2;
        String strA0t;
        HT4 ht4;
        String strA0k3;
        CharSequence charSequence;
        String strA0t2;
        if (c89744Gn.A01 != 1935729872) {
            return null;
        }
        JTJ jtj = (JTJ) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C44101wk c44101wk = (C44101wk) c1gf.A00;
        HT4 ht42 = (HT4) jtj.A03;
        EnumC46569MFw enumC46569MFw = jtj.A01;
        C25633Bzl c25633Bzl = (C25633Bzl) c4aq;
        FbUserSession fbUserSession = c25633Bzl.A00;
        C35254Gon c35254Gon = c25633Bzl.A03;
        MigColorScheme migColorScheme = c25633Bzl.A02;
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, fbUserSession);
        C18O.A1N(c35254Gon, 4, migColorScheme);
        C271918d c271918dA00 = C271918d.A00(82687);
        if (enumC46569MFw != null) {
            int iOrdinal = enumC46569MFw.ordinal();
            if (iOrdinal != 0 && iOrdinal != 3) {
                if (iOrdinal == zA0Q) {
                    c45131yYA0W = AbstractC22352AkD.A0W();
                    C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                    C26u c26uA00 = C26D.A00(c44101wk);
                    c26uA00.A0T();
                    c26uA00.A2V();
                    c26uA00.A1Q(AbstractC26294Cb3.A00(c44101wk, migColorScheme));
                    c26uA00.A11(16.0f);
                    BZP bzpA05 = C25452Bwq.A05(c44101wk);
                    bzpA05.A2Q(fbUserSession);
                    bzpA05.A2R(migColorScheme);
                    c26uA00.A2P(bzpA05.A2N());
                    c51502PvA00.A04(c26uA00);
                    c45131yYA0W.A00(c51502PvA00);
                } else {
                    if (iOrdinal != 2) {
                        throw AnonymousClass002.A05(enumC46569MFw, "Received invalid state: ", AnonymousClass001.A0k());
                    }
                    C26771CjI c26771CjI = (C26771CjI) c271918dA00.get();
                    Context contextA00 = C41681s6.A00(c44101wk);
                    if (ht42 != null) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        HT4 ht43 = (HT4) ht42.A0U(C58462jc.class, -1979197576);
                        if (ht43 != null) {
                            HT4 ht4A0J = C18N.A0J(ht43, C58462jc.class, -1147692044, -1011759059);
                            if (ht4A0J != null && (strA0t2 = ht4A0J.A0t(434280568)) != null && strA0t2.length() != 0) {
                                builder.add((Object) A00(C0RG.A0C, strA0t2, AbstractC165617oR.A0D(c26771CjI.A00).A04(EnumC34131dQ.A5l)));
                            }
                            ImmutableList immutableListA0Z = ht43.A0Z(-700304584);
                            if (!immutableListA0Z.isEmpty() && (charSequence = (CharSequence) immutableListA0Z.get(0)) != null && charSequence.length() != 0) {
                                builder.add((Object) A00(C0RG.A00, (String) AbstractC93744aC.A0g(immutableListA0Z, 0), AbstractC165617oR.A0D(c26771CjI.A00).A04(EnumC34131dQ.A4j)));
                            }
                            HT4 ht4A0J2 = C18N.A0J(ht43, C58462jc.class, -2079744029, -1632537401);
                            if (ht4A0J2 != null && (ht4 = (HT4) ht4A0J2.A0Q(C58462jc.class, 102924495)) != null && (strA0k3 = ht4.A0k()) != null && strA0k3.length() != 0) {
                                builder.add((Object) A00(C0RG.A0Y, strA0k3, AbstractC165617oR.A0D(c26771CjI.A00).A04(EnumC34131dQ.A4h)));
                            }
                            HT4 ht4A0J3 = C18N.A0J(ht43, C58462jc.class, 1533433723, 749194391);
                            if (ht4A0J3 != null && (strA0t = ht4A0J3.A0t(-1603053855)) != null && strA0t.length() != 0) {
                                builder.add((Object) A00(C0RG.A01, strA0t, AbstractC165617oR.A0D(c26771CjI.A00).A04(EnumC34131dQ.A50)));
                            }
                            CMT cmt = CMT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            if (ht43.A0h(cmt, 1370479914) != cmt) {
                                AbstractC93754aD.A13(contextA00);
                                HT4 ht44 = (HT4) ht42.A0U(C58462jc.class, -1979197576);
                                if (ht44 != null) {
                                    if (ht44.A0h(cmt, 1370479914) == CMT.SHOW_UNAVAILABLE) {
                                        string = contextA00.getString(2132019542);
                                    } else {
                                        HT4 ht4A0J4 = C18N.A0J(ht44, C58462jc.class, -894778289, -848902401);
                                        if (ht4A0J4 != null && (strA0k = ht4A0J4.A0k()) != null && strA0k.length() != 0) {
                                            StringBuilder sbA0n = AnonymousClass001.A0n(strA0k);
                                            HT4 ht4A0J5 = C18N.A0J(ht44, C58462jc.class, -235258472, -1413924990);
                                            if (ht4A0J5 != null && (strA0k2 = ht4A0J5.A0k()) != null && strA0k2.length() != 0) {
                                                sbA0n.append(", ");
                                                sbA0n.append(strA0k2);
                                            }
                                            string = sbA0n.toString();
                                        }
                                    }
                                    C24750yX.A0C(string);
                                    builder.add((Object) A00(C0RG.A0j, string, AbstractC165617oR.A0D(c26771CjI.A00).A04(EnumC34131dQ.A22)));
                                }
                            }
                        }
                        builder.add((Object) A00(C0RG.A0N, AbstractC93744aC.A0k(contextA00.getResources(), 2132019552), AbstractC165617oR.A0D(c26771CjI.A00).A04(EnumC34131dQ.A0J)));
                        ImmutableList immutableListBuild = builder.build();
                        if (immutableListBuild != null) {
                            c45131yYA0W = AbstractC22352AkD.A0W();
                            C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                            HT4 ht45 = (HT4) ht42.A0U(C58462jc.class, -1979197576);
                            if (ht45 == null || (strA0l = ht45.A0l()) == null) {
                                strA0l = "";
                            }
                            C24476BgP c24476BgP = new C24476BgP();
                            c24476BgP.A00 = fbUserSession;
                            c24476BgP.A04 = strA0l;
                            c24476BgP.A02 = c35254Gon;
                            c24476BgP.A03 = immutableListBuild;
                            c24476BgP.A01 = migColorScheme;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c51502PvA002.A05(c24476BgP);
                            AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA002);
                        }
                    }
                }
            }
            C45141yZ c45141yZ = c45131yYA0W.A00;
            C24750yX.A0C(c45141yZ);
            return c45141yZ;
        }
        ((C0NH) C272118f.A01(65727)).DBI("BusinessProfileInformationUnitSectionSpec", "RenderSection FetchState is null");
        c45131yYA0W = AbstractC22352AkD.A0W();
        C45141yZ c45141yZ2 = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ2);
        return c45141yZ2;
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
        c38742IXf.A05 = new C25641Bzt(str, 1);
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, C25633Bzl.class, "BusinessProfileInformationUnitSection");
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
                C25633Bzl c25633Bzl = (C25633Bzl) abstractC874845h;
                C26078CQv c26078CQv = this.A01;
                C26078CQv c26078CQv2 = c25633Bzl.A01;
                if (c26078CQv == null) {
                    if (c26078CQv2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25633Bzl.A02;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C35254Gon c35254Gon = this.A03;
                C35254Gon c35254Gon2 = c25633Bzl.A03;
                if (c35254Gon != null) {
                    if (!c35254Gon.equals(c35254Gon2)) {
                        return false;
                    }
                } else if (c35254Gon2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25633Bzl.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                String str = this.A04;
                String str2 = c25633Bzl.A04;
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
