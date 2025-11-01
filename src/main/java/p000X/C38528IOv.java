package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38528IOv extends C1H4 {
    public final AnonymousClass473 A00;
    public final C37465HrF A01;
    public final C41782JnS A02;

    public C38528IOv(AnonymousClass473 anonymousClass473, C41782JnS c41782JnS, C37465HrF c37465HrF) {
        C18Q.A0W(anonymousClass473, c37465HrF, c41782JnS);
        this.A00 = anonymousClass473;
        this.A01 = c37465HrF;
        this.A02 = c41782JnS;
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x041f, code lost:
    
        if (r0 != 4) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05d8  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Drawable drawableA09;
        CharSequence charSequenceExpandTemplate;
        String str;
        EnumC39812IvJ enumC39812IvJ;
        JAM jam;
        C40325J9u c40325J9u;
        EnumC39812IvJ enumC39812IvJ2;
        Drawable drawableAkb;
        JAM jam2;
        C1GB iqv;
        Application application;
        int i;
        String strA0t;
        List listA07;
        C03R[] c03rArr;
        int i2;
        Integer numA00;
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(AbstractC41986JtH.A02(c479229a));
        C37465HrF c37465HrF = this.A01;
        C41756Jn1 c41756Jn1 = (C41756Jn1) C2J4.A00(c479229a, C43765Kkn.A03(this, 44), new Object[]{c37465HrF});
        Integer num = c37465HrF.A08;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            EnumC40032Iyw enumC40032IywA0A = c37465HrF.A0A();
            EnumC39908Iwr enumC39908Iwr = c37465HrF.A07;
            drawableA09 = AbstractC42038JuL.A09(c479229a, enumC40032IywA0A, null, (enumC39908Iwr == EnumC39908Iwr.A08 || enumC39908Iwr == EnumC39908Iwr.A0A || enumC39908Iwr == EnumC39908Iwr.A02 || enumC39908Iwr == EnumC39908Iwr.A09) ? null : AbstractC42038JuL.A0B(c479229a, EnumC40033Iyx.A2u, null));
        } else {
            drawableA09 = null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165607oQ.A1O(c41681s6);
        JZ6 jz6 = null;
        if (c37465HrF.A0J) {
            int iOrdinal = c37465HrF.A07.ordinal();
            if (iOrdinal == 9 || iOrdinal == 12) {
                Serializable serializable = c37465HrF.A01.getSerializable(AbstractC22351AkC.A00(425));
                C24750yX.A0K(serializable, AbstractC22351AkC.A00(663));
                int iOrdinal2 = ((CKE) serializable).ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Application application2 = c37465HrF.A00;
                        strA0t = C18N.A0t(application2, 2132026826);
                        listA07 = C24750yX.A07(C18N.A17(application2.getString(2132026605), c37465HrF.A03.A00));
                        jz6 = new JZ6(null, strA0t, listA07);
                    } else if (iOrdinal2 != 5) {
                    }
                }
                application = c37465HrF.A00;
                i = 2132026825;
                strA0t = C18N.A0t(application, i);
            } else if (iOrdinal != 10) {
                if (iOrdinal == 11) {
                    application = c37465HrF.A00;
                    i = 2132019218;
                } else if (C37465HrF.A03(c37465HrF) || (C37465HrF.A06(c37465HrF) && (((numA00 = AbstractC41152Jd1.A00(c37465HrF.A09)) == C0RG.A02 || numA00 == C0RG.A15 || numA00 == C0RG.A1G || numA00 == C0RG.A1O || numA00 == C0RG.A03 || numA00 == C0RG.A04 || numA00 == C0RG.A05 || numA00 == C0RG.A07 || numA00 == C0RG.A08 || numA00 == C0RG.A0B || numA00 == C0RG.A0D) && C42031JuB.A04(c37465HrF.A02)))) {
                    application = c37465HrF.A00;
                    i = 2132026614;
                } else {
                    if (c37465HrF.A07 == EnumC39908Iwr.A09) {
                        C24750yX.A0G(c37465HrF.A02, 0);
                    }
                    if (!C37465HrF.A05(c37465HrF)) {
                        application = c37465HrF.A00;
                        strA0t = C18N.A0t(application, 2132026640);
                        c03rArr = new C03R[2];
                        i2 = 2132026615;
                        String string = application.getString(i2);
                        C41782JnS c41782JnS = c37465HrF.A03;
                        AbstractC36436HSr.A1V(string, c41782JnS.A04, c03rArr, 0);
                        AbstractC36436HSr.A1V(application.getString(2132026605), c41782JnS.A00, c03rArr, 1);
                        listA07 = AbstractC16250gj.A1H(c03rArr);
                        jz6 = new JZ6(null, strA0t, listA07);
                    }
                }
                strA0t = C18N.A0t(application, i);
            } else {
                C24750yX.A0G(c37465HrF.A02, 0);
                C1BN.A02();
                C272118f.A01(67782);
                application = c37465HrF.A00;
                strA0t = application.getString(2132026825);
                C24750yX.A0F(strA0t);
            }
            c03rArr = new C03R[2];
            i2 = 2132026613;
            String string2 = application.getString(i2);
            C41782JnS c41782JnS2 = c37465HrF.A03;
            AbstractC36436HSr.A1V(string2, c41782JnS2.A04, c03rArr, 0);
            AbstractC36436HSr.A1V(application.getString(2132026605), c41782JnS2.A00, c03rArr, 1);
            listA07 = AbstractC16250gj.A1H(c03rArr);
            jz6 = new JZ6(null, strA0t, listA07);
        }
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, jA0B);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA04 = AbstractC22352AkD.A04(interfaceC44803L6iA00.DBW(EnumC40030Iyu.A1D));
        Integer num3 = C0RG.A0G;
        C29X c29xA002 = C61682qx.A00(null, num3, 0, jA04);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (c37465HrF.A07 == EnumC39908Iwr.A09) {
            C24750yX.A0G(c37465HrF.A02, 0);
        }
        Integer num4 = C0RG.A00;
        if (num != num4) {
            if (num == num2) {
                C29X c29xA0Y = AbstractC22362AkN.A0Y(C61692qy.A01(AbstractC36438HSt.A0i(C61682qx.A00(null, num4, 0, c37465HrF.A09()), 0, c37465HrF.A08()), num4, C28u.CENTER, 1), AbstractC165607oQ.A0s(C0RG.A0A, 0, AbstractC165627oS.A0G()), 0, Double.doubleToRawLongBits(c37465HrF.A07.ordinal() == 11 ? 20.0d : 0.0d));
                if (drawableA09 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA09, c2h4A0V2.A00, 0);
                c49312FhA0g.A2T(scaleType);
                c49312FhA0g.A2P();
                iqv = AbstractC22354AkF.A0e(c29xA0Y, c49312FhA0g);
            } else {
                boolean zBWM = AbstractC41986JtH.A03(c2h4A0V2).BWM();
                int iOrdinal3 = c37465HrF.A07.ordinal();
                if (iOrdinal3 == 9) {
                    if (zBWM) {
                        str = C82V.A00(JK4.A04).A02;
                        enumC39812IvJ = EnumC39812IvJ.A04;
                    } else {
                        str = C82V.A00(JK4.A05).A02;
                        enumC39812IvJ = EnumC39812IvJ.A05;
                    }
                    jam = null;
                } else if (iOrdinal3 == 12) {
                    String str2 = C82V.A00(zBWM ? JK4.A00 : JK4.A01).A02;
                    jam = null;
                    c40325J9u = new C40325J9u();
                    c40325J9u.A02 = str2;
                    c40325J9u.A00 = null;
                    c40325J9u.A01 = jam;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    enumC39812IvJ2 = c40325J9u.A00;
                    if (enumC39812IvJ2 == null) {
                        C24750yX.A0G(c2h4A0V2, 0);
                        Object objA0M = c2h4A0V2.AgU().A0M(JAC.class);
                        if (objA0M == null) {
                            throw AnonymousClass001.A0O();
                        }
                        drawableAkb = ((JAC) objA0M).A01.Akb(AbstractC480329m.A00(c2h4A0V2), enumC39812IvJ2);
                    } else {
                        drawableAkb = null;
                    }
                    jam2 = c40325J9u.A01;
                    C29X c29xA0i = AbstractC36438HSt.A0i(C61682qx.A00(null, num4, 0, c37465HrF.A09()), 0, c37465HrF.A08());
                    int iA02 = AbstractC165617oR.A02(c2h4A0V2, c37465HrF.A08());
                    int iA022 = AbstractC165617oR.A02(c2h4A0V2, c37465HrF.A09());
                    C29X c29xA003 = jam2 == null ? C61672qw.A00(c29xA0i, C0RG.A0Y, iA02 <= 0 ? 1.0f : iA022 / iA02, 1) : C61682qx.A00(C61692qy.A01(C61672qw.A00(c29xA0i, C0RG.A0Y, iA02 <= 0 ? 1.0f : iA022 / iA02, 1), num4, C28u.CENTER, 1), C0RG.A0H, 0, AbstractC165617oR.A06());
                    String str3 = c40325J9u.A02;
                    iqv = new IQV(drawableAkb, c29xA003, !AbstractC41986JtH.A03(c2h4A0V2).BWM() ? 288955649 : null, null, str3, AbstractC93734aB.A18(str3, Math.max(0, str3.length() - 10)), null, 0L, true, true);
                    if (jam2 != null) {
                        int iA00 = InterfaceC44637Kzw.A00(AbstractC41986JtH.A03(c2h4A0V2), interfaceC44803L6iA00, EnumC40033Iyx.A1i);
                        C29X c29xA004 = C61682qx.A00(C61692qy.A01(null, num4, C28u.CENTER, 1), C0RG.A0H, 0, AbstractC165617oR.A06());
                        long j = jam2.A00;
                        long j2 = jam2.A01;
                        long jA042 = AbstractC165617oR.A04();
                        boolean z = !jam2.A02;
                        boolean z2 = !jam2.A03;
                        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c2h4A0V2.A00, false);
                        AbstractC22361AkM.A1L(c2h4A0V2, c6g4A0O, iA00, j);
                        AbstractC22360AkL.A1H(c2h4A0V2, c6g4A0O, j2);
                        c6g4A0O.A2X(iA00);
                        c6g4A0O.A2R();
                        c6g4A0O.A2Q();
                        c6g4A0O.A2a(AbstractC165617oR.A02(c2h4A0V2, jA042));
                        c6g4A0O.A2g(z);
                        c6g4A0O.A2h(z2);
                        c6g4A0O.A2e(true);
                        c6g4A0O.A2f(true);
                        c6g4A0O.A2d(iqv);
                        AbstractC49322Fi.A00(c6g4A0O, c29xA004);
                        iqv = c6g4A0O.A2N();
                    }
                } else {
                    if (iOrdinal3 != 10) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    str = C82V.A00(zBWM ? JK4.A02 : JK4.A03).A02;
                    long jA0E = AbstractC165627oS.A0E();
                    enumC39812IvJ = null;
                    jam = new JAM();
                    jam.A00 = jA0E;
                    jam.A01 = jA0B;
                    jam.A02 = true;
                    jam.A03 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                c40325J9u = new C40325J9u();
                c40325J9u.A02 = str;
                c40325J9u.A00 = enumC39812IvJ;
                c40325J9u.A01 = jam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                enumC39812IvJ2 = c40325J9u.A00;
                if (enumC39812IvJ2 == null) {
                }
                jam2 = c40325J9u.A01;
                C29X c29xA0i2 = AbstractC36438HSt.A0i(C61682qx.A00(null, num4, 0, c37465HrF.A09()), 0, c37465HrF.A08());
                int iA023 = AbstractC165617oR.A02(c2h4A0V2, c37465HrF.A08());
                int iA0222 = AbstractC165617oR.A02(c2h4A0V2, c37465HrF.A09());
                if (jam2 == null) {
                }
                String str32 = c40325J9u.A02;
                iqv = new IQV(drawableAkb, c29xA003, !AbstractC41986JtH.A03(c2h4A0V2).BWM() ? 288955649 : null, null, str32, AbstractC93734aB.A18(str32, Math.max(0, str32.length() - 10)), null, 0L, true, true);
                if (jam2 != null) {
                }
            }
            c2h4A0V2.A00(iqv);
            String strA0B = c37465HrF.A0B();
            int iOrdinal4 = c37465HrF.A07.ordinal();
            c2h4A0V2.A00(new IQY(null, AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, AbstractC165617oR.A03()), 0, Double.doubleToRawLongBits((iOrdinal4 == 9 || iOrdinal4 == 11) ? 12.0d : 32.0d)), EnumC65342xb.CENTER, null, EnumC40033Iyx.A2Q, (iOrdinal4 == 9 || iOrdinal4 == 10) ? EnumC40028Iys.A0R : EnumC40028Iys.A0S, new C39688ItG(AbstractC165627oS.A0F(), jA0B), strA0B, null, null, null, 0, 0, false));
        }
        JZ6 jz62 = c41756Jn1.A01;
        if (jz62 != null) {
            String str4 = jz62.A01;
            List list = jz62.A02;
            if (list != null) {
                ArrayList arrayListA1S = AnonymousClass177.A1S(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C03R c03rA12 = AbstractC22353AkE.A12(it);
                    arrayListA1S.add(JGP.A00(c2h4A0V2, new HK9(AbstractC480329m.A00(c2h4A0V2), this, C43984Kob.A00(c03rA12, 49), (String) c03rA12.second, 25)));
                }
                CharSequence charSequenceA0C = AbstractC36441HSw.A0C(str4, arrayListA1S);
                if (charSequenceA0C == null) {
                    charSequenceA0C = str4;
                }
                C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num3, 0, AbstractC22363AkO.A03()), 0, AbstractC165617oR.A06()), num4, C28u.CENTER, 1);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                EnumC40028Iys enumC40028Iys = jz62.A00;
                if (enumC40028Iys == null) {
                    enumC40028Iys = EnumC40028Iys.A12;
                }
                AbstractC165627oS.A1I(new IQY(null, null, EnumC65342xb.CENTER, null, EnumC40033Iyx.A2Q, enumC40028Iys, C39688ItG.A00(AbstractC165627oS.A0F()), charSequenceA0C, null, null, null, 0, 0, false), c41681s63, c2h4A0V3, c2h4A0V2, c29xA01);
            }
        }
        JZ6 jz63 = c41756Jn1.A00;
        if (jz63 != null) {
            String str5 = jz63.A01;
            List list2 = jz63.A02;
            if (list2 != null) {
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    C03R c03rA122 = AbstractC22353AkE.A12(it2);
                    arrayListA1S2.add(JGP.A00(c2h4A0V2, new HK9(AbstractC480329m.A00(c2h4A0V2), this, C43982KoZ.A00(c03rA122, 1), (String) c03rA122.second, 25)));
                }
                CharSequence charSequenceA0C2 = AbstractC36441HSw.A0C(str5, arrayListA1S2);
                if (charSequenceA0C2 == null) {
                    charSequenceA0C2 = str5;
                }
                AnonymousClass473 anonymousClass473 = this.A00;
                Context contextA00 = AbstractC480329m.A00(c2h4A0V2);
                C43982KoZ c43982KoZA00 = C43982KoZ.A00(this, 0);
                C24750yX.A0G(anonymousClass473, 0);
                MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextA00);
                FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
                C24750yX.A0J(fbUserSession, migColorSchemeA0Y);
                C24469BgI c24469BgI = new C24469BgI();
                c24469BgI.A02 = anonymousClass473;
                c24469BgI.A00 = fbUserSession;
                c24469BgI.A01 = migColorSchemeA0Y;
                c24469BgI.A03 = charSequenceA0C2;
                c24469BgI.A04 = c43982KoZA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(c24469BgI);
            }
        }
        List<JZ5> list3 = c41756Jn1.A02;
        if (list3 != null) {
            for (JZ5 jz5 : list3) {
                EnumC40032Iyw enumC40032Iyw = jz5.A00;
                JZ6 jz64 = jz5.A01;
                List list4 = jz64.A02;
                if (list4 != null) {
                    String str6 = jz64.A01;
                    Context contextA002 = AbstractC480329m.A00(c2h4A0V2);
                    Object obj = ((C03R) AbstractC12100Xa.A0U(list4)).second;
                    if (obj == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    charSequenceExpandTemplate = TextUtils.expandTemplate(str6, JGP.A00(c2h4A0V2, new HK9(contextA002, this, C43982KoZ.A00(list4, 2), (String) obj, 25)));
                    if (charSequenceExpandTemplate == null) {
                        charSequenceExpandTemplate = jz64.A01;
                    }
                }
                JZ6 jz65 = jz5.A02;
                String str7 = jz65 != null ? jz65.A01 : null;
                IM5 im5 = new IM5();
                im5.A00 = enumC40032Iyw;
                im5.A01 = charSequenceExpandTemplate;
                im5.A02 = str7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(im5);
            }
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        if (jz6 != null) {
            JZ6 jz66 = jz6;
            String str8 = jz66.A01;
            List list5 = jz66.A02;
            if (list5 != null) {
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(list5);
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    C03R c03rA123 = AbstractC22353AkE.A12(it3);
                    arrayListA1S3.add(JGP.A00(c2h4A0V, new HK9(AbstractC480329m.A00(c2h4A0V), this, C43982KoZ.A00(c03rA123, 3), (String) c03rA123.second, 25)));
                }
                CharSequence charSequenceA0C3 = AbstractC36441HSw.A0C(str8, arrayListA1S3);
                if (charSequenceA0C3 == null) {
                    charSequenceA0C3 = str8;
                }
                AbstractC165627oS.A1I(new IQY(null, null, EnumC65342xb.CENTER, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0g, C39688ItG.A00(AbstractC165627oS.A0F()), charSequenceA0C3, null, null, null, 0, 0, false), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61692qy.A01(AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(num3, 0, AbstractC22363AkO.A03()), 0, AbstractC165617oR.A06()), num4, C28u.CENTER, 1));
            }
        }
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(12.0d);
        boolean z3 = c41756Jn1.A03;
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(z3 ? 0.0d : 12.0d);
        C29X c29x = new C29X(null, null);
        Integer num5 = C0RG.A09;
        C29X c29xA005 = C61682qx.A00(null, num5, 0, jDoubleToRawLongBits);
        Integer num6 = C0RG.A0A;
        C29X c29xA006 = C61682qx.A00(c29xA005, num6, 0, jDoubleToRawLongBits);
        Integer num7 = C0RG.A0B;
        C29X c29xA007 = C61682qx.A00(c29xA006, num7, 0, jDoubleToRawLongBits);
        Integer num8 = C0RG.A0D;
        C29X c29xA008 = c29x.A00(C61682qx.A00(c29xA007, num8, 0, jDoubleToRawLongBits2));
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026620);
        Integer num9 = C0RG.A0Y;
        C43765Kkn c43765KknA03 = C43765Kkn.A03(this, 42);
        Integer numA0n = AbstractC36436HSr.A0n();
        c2h4A0V.A00(new C38563IQe(c29xA008, null, null, null, null, null, null, strA08, num2, num9, num2, numA0n, numA0n, c43765KknA03, true));
        if (z3) {
            c2h4A0V.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num5, 0, jDoubleToRawLongBits), num6, 0, jA0B), num7, 0, jDoubleToRawLongBits), num8, 0, jDoubleToRawLongBits)), null, null, null, null, null, null, AbstractC480029j.A08(c2h4A0V, 2132026618), num2, C0RG.A0N, num2, numA0n, numA0n, C43765Kkn.A03(this, 43), true));
        }
        return C2H5.A05(c41681s6, c2h4A0V, c29xA00);
    }
}
