package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32060EyK extends AbstractC63432tz {
    public static final C118595iC A0D = (C118595iC) C272118f.A01(68360);

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ClickableSpan A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C32731FaG A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2BJ A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C5TV A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34441GSb A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C33894Fxj A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36305HNg A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C32060EyK() {
        super("SearchErrorStateComponent");
    }

    public static final C2H1 A05(SpannableString spannableString, MigColorScheme migColorScheme) {
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A0B;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29Y c29y = C29X.A02;
        return new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(C61682qx.A00(AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A0Y, C2GD.STATIC, 1)), C0RG.A0A, 0, C18O.A05(EnumC45451zD.A07)), C0RG.A08, true, 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableString, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false);
    }

    public static final C2H1 A06(MigColorScheme migColorScheme, String str) {
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29Y c29y = C29X.A02;
        return new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A0Y, C2GD.STATIC, 1)), C0RG.A08, true, 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false);
    }

    public static Ev1 A07(C41681s6 c41681s6) {
        C32060EyK c32060EyK = new C32060EyK();
        Ev1 ev1 = new Ev1(c32060EyK, c41681s6, 0, 0);
        ev1.A03 = new String[]{"colorScheme", "fbUserSession", "shouldShowButton", "titleTextId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        ev1.A02 = bitSetA1D;
        ev1.A01 = c32060EyK;
        ev1.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ev1;
    }

    public static final C25457Bwv A08(FNl fNl, C41681s6 c41681s6, MigColorScheme migColorScheme, String str, String str2, String str3) {
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A2T(str);
        AbstractC93744aC.A1E(c24067BZoA05, EnumC45451zD.A04);
        c24067BZoA05.A0T();
        c24067BZoA05.A1a(c41681s6.A0G(C32060EyK.class, "SearchErrorStateComponent", new Object[]{str2, str3, fNl, str}, -1570095918));
        c24067BZoA05.A2I(true);
        C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
        C24750yX.A0C(c25457BwvA2N);
        return c25457BwvA2N;
    }

    public static void A09(C26u c26u, MigColorScheme migColorScheme, Iterator it) {
        c26u.A2P(A05((SpannableString) it.next(), migColorScheme));
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1570095918) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        Object[] objArr = c89744Gn.A03;
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        FNl fNl = (FNl) objArr[2];
        String str3 = (String) objArr[3];
        FbUserSession fbUserSession = ((C32060EyK) c4aq).A02;
        AbstractC93764aE.A13(c41681s6, fbUserSession, str);
        C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
        AbstractC33017Fhv.A00(fNl, EnumC32516FNs.MSGR_SEARCH_INTEGRITY_BUTTON_CLICK, AbstractC93734aB.A0X(), str2, str3);
        c140926iVA0d.A0L(C41681s6.A00(c41681s6), AbstractC93734aB.A0F(str), fbUserSession, EnumC93794aH.A0E);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x02ef  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        List listA07;
        FO9 fo9;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A09;
        int i = this.A00;
        boolean z = this.A0C;
        String str = this.A0A;
        C5TV c5tv = this.A05;
        C2BJ c2bj = this.A04;
        C32731FaG c32731FaG = this.A03;
        C33894Fxj c33894Fxj = this.A07;
        InterfaceC36305HNg interfaceC36305HNg = this.A08;
        ClickableSpan clickableSpan = this.A01;
        C34441GSb c34441GSb = this.A06;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(migColorScheme, 2);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (c32731FaG == null) {
            if (i == 2132032681) {
                listA07 = C24750yX.A07(new SpannableString(c41681s6.A0P(2132032680)));
                if (c5tv != null) {
                    c5tv.A09(FO9.NO_INTERNET, str, null);
                }
                if (c2bj != null) {
                    c2bj.A05(FO9.NO_INTERNET);
                }
                if (c34441GSb != null) {
                    c34441GSb.A05(FO9.NO_INTERNET, str);
                }
            } else if (i == 2132032668) {
                listA07 = C24750yX.A07(new SpannableString(c41681s6.A0P(2132032667)));
                if (c5tv != null) {
                    c5tv.A09(FO9.GENERAL_ERROR, str, null);
                }
                if (c2bj != null) {
                    c2bj.A05(FO9.GENERAL_ERROR);
                }
                if (c34441GSb != null) {
                    c34441GSb.A05(FO9.GENERAL_ERROR, str);
                }
            } else {
                if (i != 2132032684) {
                    if (i == 2132032664) {
                        listA07 = C24750yX.A07(AbstractC22359AkK.A0D(AbstractC22361AkM.A0D(c41681s6.A0C, c41681s6.A0P(2132032663)), clickableSpan, "[[link_placeholder]]", c41681s6.A0P(2132032673)));
                        if (c5tv != null) {
                            c5tv.A09(FO9.GENERAL_ERROR, str, null);
                        }
                        if (c2bj != null) {
                            c2bj.A05(FO9.GENERAL_ERROR);
                        }
                        if (c34441GSb != null) {
                            fo9 = FO9.GENERAL_ERROR;
                            c34441GSb.A05(fo9, str);
                        }
                    } else {
                        if (((GJT) AbstractC272018e.A05(99214)).A01(fbUserSession)) {
                            SpannableString spannableString = new SpannableString(c41681s6.A0P(2132032656));
                            EFW efwA0p = AbstractC165627oS.A0p();
                            Context contextA00 = C41681s6.A00(c41681s6);
                            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, new A7l(fbUserSession, c41681s6, 15), migColorScheme, efwA0p);
                            C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
                            c0dkA0H.A05(abstractC30254EFdA0h, 33);
                            c0dkA0H.A03(c41681s6.A0P(2132032657));
                            c0dkA0H.A01();
                            listA07 = AbstractC16250gj.A1H(spannableString, c0dkA0H.A00());
                        } else {
                            listA07 = C24750yX.A07(new SpannableString(c41681s6.A0P(2132032708)));
                        }
                        if (c5tv != null) {
                            c5tv.A09(FO9.NO_RESULTS, str, null);
                        }
                        if (c2bj != null) {
                            c2bj.A05(FO9.NO_RESULTS);
                        }
                        if (c34441GSb != null) {
                            fo9 = FO9.NO_RESULTS;
                            c34441GSb.A05(fo9, str);
                        }
                    }
                    AbstractC22353AkE.A1G(c26uA01, migColorScheme);
                    c26uA01.A2V();
                    c26uA01.A2U();
                    c26uA01.A10(48.0f);
                    c26uA01.A0y(C18N.A1X(C1CO.A08(), 36324385258362389L) ? 48.0f : 220.0f);
                    return c26uA01.A00;
                }
                listA07 = C24750yX.A07(new SpannableString(c41681s6.A0P(2132032683)));
                if (c5tv != null) {
                    c5tv.A09(FO9.GENERAL_ERROR, str, null);
                }
                if (c2bj != null) {
                    c2bj.A05(FO9.GENERAL_ERROR);
                }
                if (c34441GSb != null) {
                    c34441GSb.A05(FO9.GENERAL_ERROR, str);
                }
            }
            C29T c29t = C29T.A0D;
            C29V c29v = C29V.A09;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            String strA0C = c41681s6.A0E.A0C(i);
            C29Y c29y = C29X.A02;
            c26uA01.A2P(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(null, C0RG.A0Y, C2GD.STATIC, zA0Q ? 1 : 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0C, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, zA0Q, false, false, false, false));
            Iterator it = listA07.iterator();
            while (it.hasNext()) {
                A09(c26uA01, migColorScheme, it);
            }
            if (z) {
                C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s6);
                c22934Au6A05.A2R(migColorScheme);
                c22934Au6A05.A2P(2132032707);
                AbstractC93744aC.A1E(c22934Au6A05, EnumC45451zD.A05);
                AbstractC165617oR.A1L(c22934Au6A05, new C22538AnI(28, c41681s6, interfaceC36305HNg));
                c1gbA2N = c22934Au6A05.A2N();
            }
            AbstractC22353AkE.A1G(c26uA01, migColorScheme);
            c26uA01.A2V();
            c26uA01.A2U();
            c26uA01.A10(48.0f);
            c26uA01.A0y(C18N.A1X(C1CO.A08(), 36324385258362389L) ? 48.0f : 220.0f);
            return c26uA01.A00;
        }
        List listA072 = C24750yX.A07(new SpannableString(c32731FaG.A03));
        if (c5tv != null) {
            c5tv.A09(FO9.GENERAL_ERROR, str, null);
        }
        if (c2bj != null) {
            c2bj.A05(FO9.GENERAL_ERROR);
        }
        if (c34441GSb != null) {
            c34441GSb.A05(FO9.GENERAL_ERROR, str);
        }
        if (C18N.A1X(C1CO.A08(), 36324385258296852L)) {
            Integer num = c32731FaG.A00;
            if (num == null || num.intValue() != zA0Q) {
                C273418w c273418wA0X = AbstractC93734aB.A0X();
                EnumC32516FNs enumC32516FNs = EnumC32516FNs.MSGR_SEARCH_INTEGRITY_IMPRESSION;
                FNl fNl = FNl.T1;
                AbstractC33017Fhv.A00(fNl, enumC32516FNs, c273418wA0X, str, null);
                c26uA01.A2P(A06(migColorScheme, c32731FaG.A04));
                Iterator it2 = listA072.iterator();
                while (it2.hasNext()) {
                    A09(c26uA01, migColorScheme, it2);
                }
                c1gbA2N = A08(fNl, c41681s6, migColorScheme, c32731FaG.A02, c32731FaG.A01, str);
            } else {
                C273418w c273418wA0X2 = AbstractC93734aB.A0X();
                EnumC32516FNs enumC32516FNs2 = EnumC32516FNs.MSGR_SEARCH_INTEGRITY_IMPRESSION;
                FNl fNl2 = FNl.T2;
                AbstractC33017Fhv.A00(fNl2, enumC32516FNs2, c273418wA0X2, str, null);
                c26uA01.A2P(A06(migColorScheme, c32731FaG.A04));
                Iterator it3 = listA072.iterator();
                while (it3.hasNext()) {
                    A09(c26uA01, migColorScheme, it3);
                }
                c26uA01.A2P(A08(fNl2, c41681s6, migColorScheme, c32731FaG.A02, c32731FaG.A01, str));
                String strA0P = c41681s6.A0P(2132023837);
                C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
                c22765ArHA05.A2R(migColorScheme);
                AbstractC93744aC.A1E(c22765ArHA05, EnumC45451zD.A04);
                c22765ArHA05.A0T();
                AbstractC165617oR.A1L(c22765ArHA05, new HKA(c33894Fxj, c41681s6, str, strA0P, 2));
                c22765ArHA05.A2T(strA0P);
                c1gbA2N = c22765ArHA05.A2N();
            }
        } else {
            c26uA01.A2P(A06(migColorScheme, c32731FaG.A04));
            Iterator it4 = listA072.iterator();
            while (it4.hasNext()) {
                A09(c26uA01, migColorScheme, it4);
            }
            c1gbA2N = A08(null, c41681s6, migColorScheme, c32731FaG.A02, c32731FaG.A01, null);
        }
        c26uA01.A2P(c1gbA2N);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        c26uA01.A2V();
        c26uA01.A2U();
        c26uA01.A10(48.0f);
        c26uA01.A0y(C18N.A1X(C1CO.A08(), 36324385258362389L) ? 48.0f : 220.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A06, this.A03, this.A02, Boolean.valueOf(this.A0B), this.A01, this.A04, this.A0A, this.A07, Boolean.valueOf(this.A0C), Integer.valueOf(this.A00), this.A08, this.A05};
    }
}
