package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.favicon.MigFaviconColorMapping;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197019Pu extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C201709hf A02;

    public C197019Pu() {
        super("PaymentsBubbleLightspeedXMA");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float A05(Uri uri, int i) {
        float f;
        float f2;
        float f3;
        String queryParameter;
        try {
            String queryParameter2 = uri.getQueryParameter(Property.ICON_TEXT_FIT_HEIGHT);
            queryParameter = uri.getQueryParameter(Property.ICON_TEXT_FIT_WIDTH);
            f = !TextUtils.isEmpty(queryParameter2) ? Float.parseFloat(queryParameter2) : 0.0f;
            try {
            } catch (NumberFormatException e) {
                e = e;
                C18960nH.A0H("PaymentsBubbleLightspeedXMASpec", "Number format exception while parsing height and width", e);
                if (f > 0.0f) {
                    f2 = 1.5f;
                    f3 = i;
                }
                return f3 * f2;
            }
        } catch (NumberFormatException e2) {
            e = e2;
            f = 0.0f;
        }
        float f4 = !TextUtils.isEmpty(queryParameter) ? Float.parseFloat(queryParameter) : 0.0f;
        if (f > 0.0f || f4 <= 0.0f) {
            f2 = 1.5f;
            f3 = i;
        } else {
            f3 = f4 / f;
            f2 = i;
        }
        return f3 * f2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static C83K A06(C201369gx c201369gx) {
        U9Q u9q = EnumC45781zm.A0H;
        if (c201369gx == null) {
            return null;
        }
        String str = c201369gx.A01;
        switch (str.hashCode()) {
            case -255097974:
                if (str.equals("IN_DISPUTE")) {
                    u9q = MigFaviconColorMapping.A0G;
                    break;
                }
                break;
            case 183181625:
                if (str.equals("COMPLETE")) {
                    u9q = MigFaviconColorMapping.A0C;
                    break;
                }
                break;
            case 907287315:
                if (str.equals("PROCESSING")) {
                    u9q = MigFaviconColorMapping.A0K;
                    break;
                }
                break;
        }
        String str2 = c201369gx.A00;
        switch (str2.hashCode()) {
            case -1241727810:
                if (str2.equals("CURRENCY_POUND")) {
                    return C83J.A00(EnumC34131dQ.A2R, MigFaviconColorMapping.A0H, u9q);
                }
                return null;
            case -971118536:
                if (str2.equals("CURRENCY_USD")) {
                    return C83J.A00(EnumC34131dQ.A2T, MigFaviconColorMapping.A0H, u9q);
                }
                return null;
            case -225075235:
                if (str2.equals("DOCUMENT_COMPLETE")) {
                    return C83J.A00(EnumC34131dQ.A2k, MigFaviconColorMapping.A0H, u9q);
                }
                return null;
            case -40065409:
                if (str2.equals("CURRENCY_PESO")) {
                    return C83J.A00(EnumC34131dQ.A2Q, MigFaviconColorMapping.A0H, u9q);
                }
                return null;
            case 213142432:
                if (str2.equals("CURRENCY_THAI_BAHT")) {
                    return C83J.A00(EnumC34131dQ.A2S, MigFaviconColorMapping.A0H, u9q);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(Long.toString(0L)));
        return c45111yWA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x026b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass271 anonymousClass271;
        C1GB c1gbA2N;
        AnonymousClass271 anonymousClass2712;
        AnonymousClass271 anonymousClass2713;
        C2H9 c2h9A2N;
        C26u c26uA01;
        C26T c26tA0X;
        C201369gx c201369gx;
        AnonymousClass271 anonymousClass2714;
        C2H9 c2h9A2N2;
        C2H9 c2h9A2N3;
        final FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        final C201709hf c201709hf = this.A02;
        final A12 a12 = (A12) AbstractC272018e.A07(c41681s6.A0C, 69146);
        C183928l4 c183928l4 = (C183928l4) C272118f.A01(66545);
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
        anonymousClass837A05.A2R(migColorScheme);
        String str = c201709hf.A0H;
        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
        anonymousClass835.A0P = str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        if (str == null) {
            ImmutableList immutableList = c201709hf.A06;
            while (i < immutableList.size()) {
                if (!AbstractC29281Ij.A0A(((C201499hI) immutableList.get(i)).A03)) {
                    sbA0k.append(((C201499hI) immutableList.get(i)).A03);
                    sbA0k.append(": ");
                }
                if (!AbstractC29281Ij.A0A(((C201499hI) immutableList.get(i)).A02)) {
                    sbA0k.append(((C201499hI) immutableList.get(i)).A02);
                }
                if (i != immutableList.size() - 1) {
                    sbA0k.append("\n");
                }
                i++;
            }
        } else {
            ImmutableList immutableList2 = c201709hf.A08;
            while (i < immutableList2.size()) {
                sbA0k.append(C18N.A0w(immutableList2, i));
                if (i != immutableList2.size() - 1) {
                    sbA0k.append("\n");
                }
                i++;
            }
        }
        anonymousClass835.A0O = sbA0k.toString();
        String str2 = c201709hf.A0F;
        if (AbstractC29281Ij.A0A(str2) || (c201369gx = c201709hf.A01) == null) {
            anonymousClass271 = null;
        } else {
            String str3 = c201709hf.A0E;
            C83K c83kA06 = A06(c201369gx);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            if (c83kA06 != null) {
                C140516hm c140516hmA05 = C140506hl.A05(c41681s6);
                c140516hmA05.A2P(fbUserSession);
                c140516hmA05.A2R(migColorScheme);
                c140516hmA05.A2Q(c83kA06);
                C140506hl c140506hlA2N = c140516hmA05.A2N();
                C44301x5 c44301x5 = new C44301x5();
                c140506hlA2N.measure(c41681s6, 0, 0, c44301x5);
                if (c44301x5.A01 > 0) {
                    AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A013.A0Y(0.0f);
                    anonymousClass273A013.A0Z(0.0f);
                    AbstractC165617oR.A1I(anonymousClass273A013, EnumC45451zD.A04);
                    anonymousClass273A013.A2P(c140506hlA2N);
                    anonymousClass2714 = anonymousClass273A013.A00;
                } else {
                    anonymousClass2714 = null;
                }
                anonymousClass273A012.A2P(anonymousClass2714);
                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                if (AbstractC29281Ij.A0A(str2)) {
                    c2h9A2N2 = null;
                } else {
                    C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                    c2heA0n.A2b();
                    c2heA0n.A2U();
                    c2heA0n.A2q(str2);
                    c2heA0n.A2g(5);
                    AbstractC93744aC.A1D(c2heA0n, EnumC45451zD.A04);
                    c2h9A2N2 = c2heA0n.A2N();
                }
                c26uA012.A2P(c2h9A2N2);
                if (AbstractC29281Ij.A0A(str3)) {
                    c2h9A2N3 = null;
                } else {
                    C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                    c2heA0n2.A2W();
                    c2heA0n2.A2V();
                    c2heA0n2.A2q(str3);
                    c2heA0n2.A2g(1);
                    AbstractC93744aC.A1D(c2heA0n2, EnumC45451zD.A04);
                    c2h9A2N3 = c2heA0n2.A2N();
                }
                c26uA012.A2P(c2h9A2N3);
                c26uA012.A2V();
                anonymousClass273A012.A2P(c26uA012.A00);
                anonymousClass273A01.A2O(anonymousClass273A012);
                anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC165617oR.A1D(anonymousClass273A01, enumC45451zD);
                AbstractC165617oR.A1B(anonymousClass273A01, enumC45451zD);
                anonymousClass271 = anonymousClass273A01.A00;
            }
        }
        anonymousClass837A05.A2P(anonymousClass271);
        String str4 = c201709hf.A0I;
        if (str4 == null || str4.isEmpty()) {
            CurrencyAmount currencyAmountA00 = c201709hf.A00();
            String strA01 = BigDecimal.ZERO.compareTo(currencyAmountA00.A01.setScale(2, 6)) == 0 ? null : c183928l4.A01(currencyAmountA00, C0RG.A0N);
            String str5 = c201709hf.A0J;
            if (str5 == null && strA01 == null) {
                c1gbA2N = null;
            } else {
                C9PG c9pg = new C9PG();
                C9JB c9jb = new C9JB(c9pg, c41681s6, 0, 0);
                c9jb.A03 = new String[]{"colorScheme", "currencyCode", "fbUserSession"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                c9jb.A02 = bitSetA1D;
                c9jb.A01 = c9pg;
                c9jb.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c9pg.A00 = fbUserSession;
                bitSetA1D.set(2);
                c9pg.A01 = migColorScheme;
                bitSetA1D.set(0);
                String str6 = currencyAmountA00.A00;
                if (str6 == null) {
                    str6 = "THB";
                }
                c9pg.A02 = str6;
                bitSetA1D.set(1);
                c9pg.A03 = strA01;
                c9pg.A04 = str5;
                c9jb.A0p(284.0f);
                c9jb.A0a(136.0f);
                AbstractC88894Cm.A05(c9jb.A02, c9jb.A03, 3);
                c9jb.A0D();
                c1gbA2N = c9jb.A01;
            }
        } else {
            C84Z c84zA06 = C84Z.A06(fbUserSession, c41681s6, migColorScheme);
            c84zA06.A01.A09 = str4;
            c84zA06.A0V(SY0.A0L == c201709hf.A04 ? 2.0270271f : 1.0f);
            c84zA06.A0p(300.0f);
            c1gbA2N = c84zA06.A2N();
        }
        anonymousClass837A05.A2Q(c1gbA2N);
        anonymousClass835.A0F = A06(c201709hf.A02);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        final String strA00 = A12.A00(c201709hf);
        C4GG it = c201709hf.A05.iterator();
        while (it.hasNext()) {
            final C209459xb c209459xb = (C209459xb) it.next();
            InterfaceC22008Ae5 interfaceC22008Ae5 = new InterfaceC22008Ae5() { // from class: X.Nro
                /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
                /* JADX WARN: Type inference failed for: r11v0, types: [boolean] */
                @Override // p000X.InterfaceC22008Ae5
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void Bus(View view, C41681s6 c41681s62, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
                    String str7;
                    String str8;
                    MK6 mk6ValueOf;
                    A12 a122 = a12;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C209459xb c209459xb2 = c209459xb;
                    String str9 = strA00;
                    C201709hf c201709hf2 = c201709hf;
                    Object obj = a122.A01.get();
                    ?? A0V = C24750yX.A0V(fbUserSession2, c209459xb2);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "user_click_p2mxma_atomic");
                    EnumC198499Zg enumC198499Zg = c209459xb2.A01;
                    String strValueOf = enumC198499Zg != null ? String.valueOf(enumC198499Zg) : "";
                    C201489hH c201489hH = c209459xb2.A00;
                    if (c201489hH != null && (str7 = c201489hH.A02) != null) {
                        Uri uriA0F = AbstractC93734aB.A0F(str7);
                        if (uriA0F.getPath() != null) {
                            String[] strArrSplit = TextUtils.split(uriA0F.getPath(), "/");
                            if (strArrSplit.length > A0V) {
                                str8 = strArrSplit[A0V == true ? 1 : 0];
                                C24750yX.A0A(str8);
                            } else {
                                str8 = "";
                            }
                            String authority = uriA0F.getAuthority();
                            String str10 = authority != null ? authority : "";
                            long jA0A = AbstractC22360AkL.A0A(uriA0F.getQueryParameter("invoice_id"));
                            if (c62112rgA0A.isSampled()) {
                                C45092LOj c45092LOj = new C45092LOj();
                                AbstractC44810L6p.A1B(c45092LOj, obj.toString());
                                c45092LOj.A07("target_name", strValueOf);
                                c45092LOj.A07("target_url", str7);
                                c45092LOj.A06("invoice_id", Long.valueOf(jA0A));
                                c45092LOj.A07("target_url_base", str10);
                                c45092LOj.A07("target_url_subpath", str8);
                                String str11 = c201489hH.A01;
                                if (str11 != null && enumC198499Zg == EnumC198499Zg.A02 && (mk6ValueOf = MK6.valueOf(AbstractC93754aD.A0t(str11))) != null) {
                                    c45092LOj.A01(mk6ValueOf, "bottom_sheet_content_type");
                                }
                                AbstractC93734aB.A1L(c62112rgA0A, AbstractC104534v3.A01());
                                AbstractC22363AkO.A15(EnumC56835SXy.A0L, c45092LOj, c62112rgA0A);
                                c62112rgA0A.Beo();
                            }
                        }
                    }
                    A12.A01(view, c209459xb2, c201709hf2, a122, str9);
                }
            };
            arrayListA0t.add(c209459xb.A06 ? new AnonymousClass834(EnumC34131dQ.A0J, C6GG.A02, EnumC45781zm.A02, interfaceC22008Ae5, c209459xb.A03, null, null, true) : AnonymousClass833.A01(interfaceC22008Ae5, c209459xb.A03));
        }
        anonymousClass835.A0V = arrayListA0t;
        anonymousClass835.A0H = (!C18N.A1X(C1CO.A08(), 2342158658508498847L) || c201709hf.A00 == null) ? null : AnonymousClass833.A00(new C21258AEn(0, a12, fbUserSession, c201709hf));
        if (c201709hf.A07.isEmpty()) {
            c26tA0X = null;
        } else {
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
            c26uA013.A2S(enumC49622Gn);
            String str7 = c201709hf.A0C;
            if (str7 == null) {
                anonymousClass2712 = null;
            } else {
                C22722AqS c22722AqSA05 = C22723AqT.A05(c41681s6);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                AbstractC93744aC.A1E(c22722AqSA05, enumC45451zD2);
                c22722AqSA05.A2P(migColorScheme);
                c22722AqSA05.A0M();
                C22723AqT c22723AqTA2N = c22722AqSA05.A2N();
                C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                c2heA0n3.A2o(C29T.A0A);
                c2heA0n3.A2V();
                c2heA0n3.A2q(str7);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A07;
                AbstractC165617oR.A1J(c2heA0n3, enumC45451zD3, anonymousClass277);
                AbstractC165617oR.A1J(c2heA0n3, enumC45451zD3, AnonymousClass277.RIGHT);
                c2heA0n3.A0L();
                C2H9 c2h9A2N4 = c2heA0n3.A2N();
                C22722AqS c22722AqSA052 = C22723AqT.A05(c41681s6);
                AbstractC93744aC.A1E(c22722AqSA052, enumC45451zD2);
                c22722AqSA052.A2P(migColorScheme);
                c22722AqSA052.A0M();
                C22723AqT c22723AqTA2N2 = c22722AqSA052.A2N();
                AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A014.A2S(enumC49622Gn);
                anonymousClass273A014.A0s(6.0f);
                anonymousClass273A014.A2P(c22723AqTA2N);
                anonymousClass273A014.A2P(c2h9A2N4);
                anonymousClass273A014.A2P(c22723AqTA2N2);
                anonymousClass2712 = anonymousClass273A014.A00;
            }
            c26uA013.A2P(anonymousClass2712);
            ImmutableList immutableList3 = c201709hf.A07;
            if (immutableList3.isEmpty()) {
                anonymousClass2713 = null;
            } else {
                AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A015.A2S(enumC49622Gn);
                anonymousClass273A015.A00.A03 = EnumC25949CKv.WRAP;
                anonymousClass273A015.A0s(6.0f);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                AbstractC165607oQ.A1J(c53gA0E, 12.0f);
                c53gA0E.A01(InterfaceC84623wX.A09);
                C53F c53f = new C53F(c53gA0E);
                C4GG it2 = immutableList3.iterator();
                while (it2.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it2);
                    if (!TextUtils.isEmpty(strA0h)) {
                        try {
                            Uri uriA04 = C0C4.A04(strA0h);
                            if (uriA04 != null) {
                                String queryParameter = uriA04.getQueryParameter("additional_text");
                                C53E c53eA06 = C53C.A06(c41681s6);
                                c53eA06.A2T(c41681s6);
                                c53eA06.A2P(uriA04);
                                c53eA06.A1s(AnonymousClass277.ALL, 4.0f);
                                c53eA06.A2R(c53f);
                                if (queryParameter == null) {
                                    c26uA01 = C26D.A01(c41681s6, null, 0);
                                    c26uA01.A0p(A05(uriA04, 32));
                                    c26uA01.A0a(32.0f);
                                    c26uA01.A2P(c53eA06.A2N());
                                } else {
                                    if (queryParameter.equals("Mobile banking transfer available")) {
                                        c53eA06.A0p(A05(uriA04, 24));
                                        c53eA06.A0a(24.0f);
                                    }
                                    AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A016.A0a(32.0f);
                                    anonymousClass273A016.A2P(c53eA06.A2N());
                                    String queryParameter2 = uriA04.getQueryParameter("additional_text");
                                    if (queryParameter2 == null) {
                                        c2h9A2N = null;
                                    } else {
                                        C29V c29v = queryParameter2.equals("Mobile banking transfer available") ? C29V.A0B : C29V.A09;
                                        C2HE c2heA0n4 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                                        c2heA0n4.A2o(C29T.A0A);
                                        c2heA0n4.A2n(c29v);
                                        c2heA0n4.A2q(queryParameter2);
                                        AnonymousClass277 anonymousClass2772 = AnonymousClass277.LEFT;
                                        EnumC45451zD enumC45451zD4 = EnumC45451zD.A07;
                                        AbstractC165617oR.A1J(c2heA0n4, enumC45451zD4, anonymousClass2772);
                                        AbstractC165617oR.A1J(c2heA0n4, enumC45451zD4, AnonymousClass277.RIGHT);
                                        AbstractC93744aC.A1E(c2heA0n4, EnumC45451zD.A05);
                                        c2h9A2N = c2heA0n4.A2N();
                                    }
                                    anonymousClass273A016.A2P(c2h9A2N);
                                    c26uA01 = C26D.A01(c41681s6, null, 0);
                                    c26uA01.A0a(32.0f);
                                    c26uA01.A2O(anonymousClass273A016);
                                    anonymousClass273A015.A2S(EnumC49622Gn.SPACE_EVENLY);
                                }
                                anonymousClass273A015.A2P(c26uA01.A00);
                            }
                        } catch (SecurityException e) {
                            C18960nH.A0H("PaymentsBubbleLightspeedXMASpec", AbstractC36434HSp.A00(191), e);
                        }
                    }
                }
                anonymousClass2713 = anonymousClass273A015.A00;
            }
            c26tA0X = AbstractC165607oQ.A0X(c26uA013, anonymousClass2713);
        }
        anonymousClass835.A08 = AbstractC165627oS.A0U(c26tA0X);
        return anonymousClass837A05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }
}
