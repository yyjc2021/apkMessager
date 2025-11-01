package com.facebook.games.nativetos.kcomponents;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import java.util.HashMap;
import java.util.List;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC272018e;
import p000X.AbstractC27654CzP;
import p000X.AbstractC37923I0t;
import p000X.AbstractC40394JCl;
import p000X.AbstractC44809L6o;
import p000X.AbstractC480029j;
import p000X.AbstractC480329m;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C06I;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0DK;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1075453g;
import p000X.C133746Pz;
import p000X.C13850cW;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C1H4;
import p000X.C22580Anz;
import p000X.C22897AtV;
import p000X.C23028Avh;
import p000X.C23031Avk;
import p000X.C23037Avq;
import p000X.C23414B7j;
import p000X.C23416B7l;
import p000X.C23423B7s;
import p000X.C24067BZo;
import p000X.C24750yX;
import p000X.C25125Bqs;
import p000X.C25457Bwv;
import p000X.C26735Cii;
import p000X.C26T;
import p000X.C273418w;
import p000X.C27483Cvs;
import p000X.C27614Cyd;
import p000X.C27658CzT;
import p000X.C28231Dh;
import p000X.C28306DUa;
import p000X.C28u;
import p000X.C29009Dkz;
import p000X.C29103DnC;
import p000X.C29138Dnl;
import p000X.C29972E3n;
import p000X.C29979E3u;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2H4;
import p000X.C2H5;
import p000X.C2IM;
import p000X.C2JB;
import p000X.C2JG;
import p000X.C41673JlX;
import p000X.C41681s6;
import p000X.C45801zo;
import p000X.C45907LmD;
import p000X.C479229a;
import p000X.C48215Mw4;
import p000X.C50192Ix;
import p000X.C50366OOc;
import p000X.C53E;
import p000X.C53V;
import p000X.C58472je;
import p000X.C5EN;
import p000X.C61672qw;
import p000X.C61682qx;
import p000X.C61692qy;
import p000X.C84783ws;
import p000X.CNG;
import p000X.CNH;
import p000X.CXK;
import p000X.DFH;
import p000X.DUZ;
import p000X.E78;
import p000X.EnumC25981CMb;
import p000X.EnumC34131dQ;
import p000X.EnumC40079Izt;
import p000X.EnumC40081Izv;
import p000X.EnumC41571rt;
import p000X.EnumC46568MFv;
import p000X.EnumC49622Gn;
import p000X.HV6;
import p000X.I1P;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC881248q;
import p000X.MJ1;
import p000X.SY2;

/* loaded from: classes6.dex */
public final class GamingLoginNativeToSComponent extends C1H4 {
    public EnumC25981CMb A00;
    public MJ1 A01;
    public CNG A02;
    public CNH A03;
    public FbUserSession A04;
    public CallerContext A05;
    public C27483Cvs A06;
    public E78 A07;
    public C273418w A08;
    public C48215Mw4 A09;
    public boolean A0A;

    private final C26T A05(FbUserSession fbUserSession, CXK cxk, C27614Cyd c27614Cyd, C45907LmD c45907LmD, C27658CzT c27658CzT, InterfaceC881248q interfaceC881248q, C29X c29x, String str, boolean z) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C28231Dh.A01(AbstractC22353AkE.A08(c41681s6.A0C), 115094);
        C24750yX.A0B(this.A05);
        C28306DUa c28306DUa = new C28306DUa(fbUserSession, cxk, c27614Cyd, c45907LmD, this, c27658CzT, c2h4A0V);
        C273418w c273418wA0L = AbstractC22364AkP.A0L(c41681s6);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
        c24067BZoA05.A2T(str);
        c24067BZoA05.A2L("");
        c24067BZoA05.A2R(AbstractC165627oS.A0o(c273418wA0L));
        c24067BZoA05.A2Q(DFH.A01(c28306DUa, 18));
        if (z) {
            c24067BZoA05.A01.A02 = EnumC34131dQ.A0J;
        }
        return AbstractC165607oQ.A0Y(c24067BZoA05.A2N(), c41681s6AgU, c2h4A0V, c29x);
    }

    private final C26T A06(InterfaceC881248q interfaceC881248q, C29X c29x, String str) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C28231Dh.A01(AbstractC22353AkE.A08(c41681s6.A0C), 115094);
        C24750yX.A0B(this.A05);
        DUZ duz = new DUZ(c2h4A0V);
        C273418w c273418wA0L = AbstractC22364AkP.A0L(c41681s6);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
        c24067BZoA05.A2T(str);
        c24067BZoA05.A2L("");
        c24067BZoA05.A2R(AbstractC165627oS.A0o(c273418wA0L));
        c24067BZoA05.A2Q(DFH.A01(duz, 18));
        return AbstractC165607oQ.A0Y(c24067BZoA05.A2N(), c41681s6AgU, c2h4A0V, c29x);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A07(MJ1 mj1, FbUserSession fbUserSession, C27614Cyd c27614Cyd, C45907LmD c45907LmD, GamingLoginNativeToSComponent gamingLoginNativeToSComponent, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        String str;
        if (C29009Dkz.A03(20, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(gamingLoginNativeToSComponent, interfaceC09350Kg, 20);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C58472je c58472jeA0G = AbstractC22364AkP.A0G(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(32);
            List list = c27614Cyd.A08;
            if (list != null) {
                c58472jeA0H.A0B("requested_permissions", list);
                c58472jeA0H.A0B("selected_permissions", c27614Cyd.A01());
                c58472jeA0H.A0A("selected_privacy_option", c27614Cyd.A00());
                C23416B7l c23416B7lA0w = c45907LmD.A0w();
                c58472jeA0H.A0A("app_id", c23416B7lA0w != null ? c23416B7lA0w.A0m() : null);
                c58472jeA0H.A0A("context_type", String.valueOf(mj1));
                EnumC46568MFv enumC46568MFv = c27614Cyd.A01;
                if (enumC46568MFv != null) {
                    c58472jeA0H.A0A("selected_profile_type", enumC46568MFv.toString());
                    c58472jeA0H.A0A("gaming_avatar_url", c27614Cyd.A04);
                    c58472jeA0H.A0A("gaming_avatar_id", c27614Cyd.A03);
                    c58472jeA0H.A0A("gaming_user_name", c27614Cyd.A05);
                    graphQlQueryParamSetA0U.A01(c58472jeA0H, "input_data");
                    graphQlQueryParamSetA0U.A01(c58472jeA0G, "nt_context");
                    C84783ws c84783ws = new C84783ws(C23414B7j.class, null, "GamingLoginNativeToSEditPermissionsBloksBottomsheetQuery", null, "fbandroid", null, -1607471815, 0, 1819375469L, 1819375469L, false, true);
                    AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
                    objA00 = C29009Dkz.A00(fbUserSession, AbstractC22354AkF.A07(c84783ws), c29009DkzA01);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    str = "selectedProfileType";
                }
            } else {
                str = "requestedPermissions";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA00;
        if (abstractC1519679d != null) {
            return abstractC1519679d.A03;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A08(MJ1 mj1, FbUserSession fbUserSession, C27614Cyd c27614Cyd, C45907LmD c45907LmD, GamingLoginNativeToSComponent gamingLoginNativeToSComponent, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        String str;
        if (C29009Dkz.A03(21, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(gamingLoginNativeToSComponent, interfaceC09350Kg, 21);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C58472je c58472jeA0G = AbstractC22364AkP.A0G(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(32);
            List list = c27614Cyd.A08;
            if (list != null) {
                c58472jeA0H.A0B("requested_permissions", list);
                c58472jeA0H.A0B("selected_permissions", c27614Cyd.A01());
                c58472jeA0H.A0A("selected_privacy_option", c27614Cyd.A00());
                C23416B7l c23416B7lA0w = c45907LmD.A0w();
                c58472jeA0H.A0A("app_id", c23416B7lA0w != null ? c23416B7lA0w.A0m() : null);
                c58472jeA0H.A0A("context_type", String.valueOf(mj1));
                EnumC46568MFv enumC46568MFv = c27614Cyd.A01;
                if (enumC46568MFv != null) {
                    c58472jeA0H.A0A("selected_profile_type", enumC46568MFv.toString());
                    c58472jeA0H.A0A("gaming_avatar_url", c27614Cyd.A04);
                    c58472jeA0H.A0A("gaming_avatar_id", c27614Cyd.A03);
                    c58472jeA0H.A0A("gaming_user_name", c27614Cyd.A05);
                    c58472jeA0H.A0A("game_orientation", gamingLoginNativeToSComponent.A00.toString());
                    graphQlQueryParamSetA0U.A01(c58472jeA0H, "input");
                    graphQlQueryParamSetA0U.A01(c58472jeA0G, "nt_context");
                    C84783ws c84783ws = new C84783ws(C23423B7s.class, null, "GamingLoginNativeToSEditPermissionDialogQuery", null, "fbandroid", null, 1720609337, 0, 3364051615L, 3364051615L, false, true);
                    AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
                    objA00 = C29009Dkz.A00(fbUserSession, AbstractC22354AkF.A07(c84783ws), c29009DkzA01);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    str = "selectedProfileType";
                }
            } else {
                str = "requestedPermissions";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA00;
        if (abstractC1519679d != null) {
            return abstractC1519679d.A03;
        }
        return null;
    }

    public static final HashMap A09(Context context) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("real_profile_text_with_and_delimiter", context.getString(2132031423));
        mapA0w.put("real_profile_text_with_comma_delimiter", context.getString(2132031424));
        mapA0w.put("gaming_profile_text_with_and_delimiter", context.getString(2132023055));
        mapA0w.put("gaming_profile_text_with_comma_delimiter", context.getString(2132023056));
        return mapA0w;
    }

    public static final void A0A(Context context, GamingLoginNativeToSComponent gamingLoginNativeToSComponent, String str) {
        if (str != null) {
            Intent intent = new Intent("android.intent.action.VIEW", C0C4.A04(str));
            intent.putExtra(AbstractC44809L6o.A00(21), AbstractC27654CzP.A01(C0RG.A08));
            intent.setFlags(268435456);
            ((C06I) C273418w.A0D(gamingLoginNativeToSComponent.A08)).A03().A0B(context, intent);
        }
    }

    public static final void A0B(Context context, Exception exc, String str) {
        C0NH c0nhA0O = C18P.A0O();
        AbstractC22355AkG.A1V((C133746Pz) AbstractC165627oS.A12(context, 49494), context.getResources().getString(2132023194));
        c0nhA0O.softReport("fb_gaming_login_native_tos_component", str, exc);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0C(FbUserSession fbUserSession, C26735Cii c26735Cii, CXK cxk, C27614Cyd c27614Cyd, C45907LmD c45907LmD, C27658CzT c27658CzT, C479229a c479229a, C2H4 c2h4, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, boolean z) {
        C26T c26tA0S;
        ImageSpan imageSpan;
        C1GB c1gbA0P;
        C1GB c1gbA0W;
        int i;
        String strA08;
        boolean z2;
        C1GB c1gbA05;
        C48215Mw4 c48215Mw4 = this.A09;
        if ((c48215Mw4 == null || !c48215Mw4.A0u) && !z) {
            c26tA0S = null;
        } else {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61672qw.A00(null, C0RG.A00, 100.0f, 0);
            C41681s6 c41681s6 = c2h4.A00;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            FbUserSession fbUserSession2 = this.A04;
            EnumC25981CMb enumC25981CMb = this.A00;
            HV6 hv6 = new HV6(c2jg2, 37);
            HV6 hv62 = new HV6(c2jg, 38);
            HashMap mapA09 = A09(AbstractC480329m.A00(c2h4A0V));
            EnumC46568MFv enumC46568MFv = (EnumC46568MFv) c2jg2.A00();
            String str = (String) c2jg3.A00();
            String str2 = (String) c2jg4.A00();
            HV6 hv63 = new HV6(c2jg3, 39);
            HV6 hv64 = new HV6(c2jg4, 40);
            C27483Cvs c27483Cvs = this.A06;
            if (c48215Mw4 != null) {
                boolean z3 = c48215Mw4.A0u;
                C18O.A1M(fbUserSession2, 1, enumC25981CMb);
                AbstractC22357AkI.A1Q(enumC46568MFv, 8, c27483Cvs);
                C25125Bqs c25125Bqs = new C25125Bqs();
                c25125Bqs.A01 = fbUserSession2;
                c25125Bqs.A04 = c45907LmD;
                c25125Bqs.A00 = enumC25981CMb;
                c25125Bqs.A0B = hv6;
                c25125Bqs.A0A = hv62;
                c25125Bqs.A07 = mapA09;
                c25125Bqs.A03 = enumC46568MFv;
                c25125Bqs.A06 = str;
                c25125Bqs.A05 = str2;
                c25125Bqs.A09 = hv63;
                c25125Bqs.A08 = hv64;
                c25125Bqs.A02 = c27483Cvs;
                c25125Bqs.A0C = z3;
                c26tA0S = AbstractC22358AkJ.A0S(c25125Bqs, c41681s6, c2h4A0V, c29xA00);
            }
        }
        c2h4.A00(c26tA0S);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits((c45907LmD.getBooleanValue(-61139396) || this.A00 != EnumC25981CMb.PORTRAIT || (c48215Mw4 != null && c48215Mw4.A0u)) ? 5.0d : 20.0d);
        C41681s6 c41681s62 = c479229a.A06;
        MJ1 mj1 = this.A01;
        String strA00 = StringLocaleUtil.A00(AbstractC480029j.A08(c479229a, 2132021585), c48215Mw4 != null ? c48215Mw4.A0b : null);
        Context context = c41681s62.A0C;
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        AbstractC22354AkF.A1A(c0dkA0H, c479229a, 2132030385);
        c0dkA0H.A07("[permission_text]", AbstractC22352AkD.A0j(c2jg));
        c0dkA0H.A04(strA00, "[developer_privacy_policy_link]", new Object[]{new C22580Anz(this, c41681s62, 3)}, 33);
        String strA082 = AbstractC480029j.A08(c479229a, 2132023053);
        SY2 sy2 = SY2.A6M;
        EnumC40081Izv enumC40081Izv = EnumC40081Izv.FILLED;
        Drawable drawableA03 = C45801zo.A03.A03(C18N.A0F(context), c26735Cii.A00.A05(context, sy2, EnumC40079Izt.SIZE_12, enumC40081Izv), context.getColor(C01872._name_removed__res_0x7f180234));
        if (drawableA03 == null) {
            imageSpan = null;
        } else {
            drawableA03.setBounds(0, 0, drawableA03.getIntrinsicWidth(), drawableA03.getIntrinsicHeight());
            imageSpan = new ImageSpan(drawableA03, 2);
        }
        c0dkA0H.A04(strA082, "[edit_this_icon]", new Object[]{imageSpan, new C23037Avq(mj1, fbUserSession, c27614Cyd, c45907LmD, this, c41681s62, c2jg, c2jg2, c2jg3, c2jg4, 0)}, 33);
        c0dkA0H.A04(AbstractC480029j.A08(c479229a, 2132023053), "[edit_this_tappable_text]", new Object[]{new C23037Avq(mj1, fbUserSession, c27614Cyd, c45907LmD, this, c41681s62, c2jg, c2jg2, c2jg3, c2jg4, 1)}, 33);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        if (A0D(c2jg)) {
            C0DK c0dkA0D = AbstractC22361AkM.A0D(context, spannableStringA00);
            c0dkA0D.A04(c48215Mw4 != null ? c48215Mw4.A0b : null, "[DEVELOPER_NAME]", new Object[]{new C23028Avh(c41681s62, 1)}, 33);
            c0dkA0D.A04(c45907LmD.A0t(-1800036138), "[DEVELOPER_PRIVACY_POLICY]", new Object[]{new C22897AtV(1, c479229a, c45907LmD, this, c41681s62)}, 33);
            spannableStringA00 = c0dkA0D.A00();
        }
        C29Y c29y2 = C29X.A02;
        long jA03 = AbstractC165617oR.A03();
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0G, 0, jA03);
        Integer num = C0RG.A0D;
        C29X c29xA003 = C61682qx.A00(c29xA002, num, 0, jDoubleToRawLongBits);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int color = AbstractC480329m.A00(c2h4A0V2).getColor(C01872._name_removed__res_0x7f180234);
        long jFloatToRawIntBits = Float.floatToRawIntBits(13.0f) | 9221683186994511872L;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, spannableStringA00, 0, color);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jFloatToRawIntBits);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        AbstractC165627oS.A1L(c2imA0Y, null, 0);
        AbstractC22358AkJ.A1M(c2imA0Y, false);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC165637oT.A1E(c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A39(true);
        c2imA0Y.A35(true);
        c2imA0Y.A38(false);
        c2imA0Y.A36(true);
        c2imA0Y.A1m(null);
        AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y), c41681s62, c2h4A0V2, c2h4, c29xA003);
        if (!A0D(c2jg) && c45907LmD.getBooleanValue(-61139396)) {
            C29X c29xA0T = AbstractC22360AkL.A0T(AbstractC165637oT.A0O(AbstractC165637oT.A0P(null, C0RG.A00, 0), num, 10.0d, 0), 0, jA03);
            C41681s6 c41681s63 = c2h4.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            Context contextA00 = AbstractC480329m.A00(c2h4A0V3);
            C0DK c0dkA0H2 = AbstractC165637oT.A0H(contextA00);
            c0dkA0H2.A03(StringLocaleUtil.A00(C18N.A0t(contextA00, 2132029004), new Object[0]));
            c0dkA0H2.A04(contextA00.getString(2132029015), "[ndfc_eea_disclosure]", new Object[]{new C23031Avk(2, contextA00, c45907LmD, this)}, 33);
            c0dkA0H2.A04(contextA00.getString(2132029016), "[ndfc_eu_resident_disclosure]", new Object[]{new C23031Avk(3, contextA00, c45907LmD, this)}, 33);
            SpannableString spannableStringA002 = c0dkA0H2.A00();
            C29X c29xA004 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c2h4A0V3.A00, spannableStringA002, 0, AbstractC480329m.A00(c2h4A0V3).getColor(C01872._name_removed__res_0x7f180234));
            AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y2, 0, jFloatToRawIntBits);
            AbstractC165647oU.A0r(typeface, c2h4A0V3, c2imA0Y2, jA04);
            AbstractC165637oT.A1G(c2imA0Y2, null, false);
            c2imA0Y2.A2T();
            c2imA0Y2.A33(null);
            AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y2, jA04), true, false);
            AbstractC165637oT.A14(null, c2h4A0V3, c29xA004, c2imA0Y2);
            c1gbA0P = C2H5.A0W(c41681s63, c2h4A0V3, c29xA0T);
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        c2h4.A00(c1gbA0P);
        if (A0D(c2jg)) {
            c1gbA0W = AbstractC22352AkD.A0P();
        } else {
            int iA03 = AbstractC22353AkE.A03(AbstractC480329m.A00(c2h4), EnumC41571rt.A1O);
            EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_16;
            long jA042 = AbstractC22363AkO.A04(18.0f);
            C48215Mw4 c48215Mw42 = this.A09;
            if (c48215Mw42 == null || !c48215Mw42.A0u) {
                C29X c29xA0T2 = AbstractC22360AkL.A0T(AbstractC165637oT.A0O(C61672qw.A00(null, C0RG.A00, 100.0f, 0), num, 10.0d, 0), 0, jA03);
                C41681s6 c41681s64 = c2h4.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                String strA0t = c45907LmD.A0t(-1800036138);
                C29X c29xA005 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
                C41681s6 c41681s65 = c2h4A0V4.A00;
                C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c41681s65, strA0t, 0, iA03);
                AbstractC165637oT.A1D(c2h4A0V4, c2imA0Y3, 0, jA042);
                AbstractC165647oU.A0r(typeface, c2h4A0V4, c2imA0Y3, jA04);
                AbstractC165637oT.A1G(c2imA0Y3, null, false);
                c2imA0Y3.A2T();
                c2imA0Y3.A33(null);
                AbstractC165647oU.A17(c2imA0Y3, AbstractC165627oS.A07(c2h4A0V4, c2imA0Y3, jA04), true, false);
                AbstractC165637oT.A14(null, c2h4A0V4, c29xA005, c2imA0Y3);
                C29X c29xA0W = AbstractC22360AkL.A0W(null, new C29972E3n(31, c2h4A0V4, c45907LmD, this), 2);
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
                I1P i1pA00 = AbstractC40394JCl.A00(c2h4A0V5.A00);
                i1pA00.A0q(SY2.AC4);
                i1pA00.A0r(enumC40081Izv);
                ((AbstractC37923I0t) i1pA00).A02 = enumC40079Izt;
                ((AbstractC37923I0t) i1pA00).A00 = 34;
                ((AbstractC37923I0t) i1pA00).A04 = new C41673JlX(EnumC41571rt.A1W);
                ((AbstractC37923I0t) i1pA00).A03 = new C41673JlX(EnumC41571rt.A12);
                AbstractC165627oS.A1H(i1pA00.A0T(this.A05), c41681s65, c2h4A0V5, c2h4A0V4, c29xA0W);
                c1gbA0W = C2H5.A0W(c41681s64, c2h4A0V4, c29xA0T2);
            } else {
                C29X c29xA0T3 = AbstractC22360AkL.A0T(AbstractC165637oT.A0O(C61672qw.A00(null, C0RG.A00, 100.0f, 0), num, 10.0d, 0), 0, jA03);
                C41681s6 c41681s66 = c2h4.A00;
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s66);
                Context contextA002 = AbstractC480329m.A00(c2h4A0V6);
                C0DK c0dkA0H3 = AbstractC165637oT.A0H(contextA002);
                String strA0t2 = C18N.A0t(contextA002, 2132029003);
                C23416B7l c23416B7lA0w = c45907LmD.A0w();
                c0dkA0H3.A03(StringLocaleUtil.A00(strA0t2, c23416B7lA0w != null ? c23416B7lA0w.A0l() : null));
                c0dkA0H3.A04(contextA002.getString(2132029006), "[privacy_policy]", new Object[]{new C23031Avk(0, contextA002, c45907LmD, this)}, 33);
                c0dkA0H3.A04(contextA002.getString(2132029007), "[terms]", new Object[]{new C23031Avk(1, contextA002, c45907LmD, this)}, 33);
                SpannableString spannableStringA003 = c0dkA0H3.A00();
                C29X c29xA006 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
                C2IM c2imA0Y4 = AbstractC165637oT.A0Y(c2h4A0V6.A00, spannableStringA003, 0, AbstractC480329m.A00(c2h4A0V6).getColor(C01872._name_removed__res_0x7f180234));
                AbstractC165637oT.A1D(c2h4A0V6, c2imA0Y4, 0, jFloatToRawIntBits);
                AbstractC165647oU.A0r(typeface, c2h4A0V6, c2imA0Y4, jA04);
                AbstractC165637oT.A1G(c2imA0Y4, null, false);
                c2imA0Y4.A2T();
                c2imA0Y4.A33(null);
                AbstractC165647oU.A17(c2imA0Y4, AbstractC165627oS.A07(c2h4A0V6, c2imA0Y4, jA04), true, false);
                AbstractC165637oT.A14(null, c2h4A0V6, c29xA006, c2imA0Y4);
                c1gbA0W = C2H5.A0W(c41681s66, c2h4A0V6, c29xA0T3);
            }
        }
        c2h4.A00(c1gbA0W);
        if (A0D(c2jg)) {
            EnumC25981CMb enumC25981CMb2 = this.A00;
            EnumC25981CMb enumC25981CMb3 = EnumC25981CMb.PORTRAIT;
            Integer num2 = C0RG.A00;
            if (enumC25981CMb2 == enumC25981CMb3) {
                C29X c29xA007 = C61672qw.A00(null, num2, 100.0f, 0);
                C29X c29xA0O = AbstractC165637oT.A0O(C61672qw.A00(null, num2, 100.0f, 0), num, 10.0d, 0);
                C41681s6 c41681s67 = c2h4.A00;
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s67);
                c2h4A0V7.A00(A05(fbUserSession, cxk, c27614Cyd, c45907LmD, c27658CzT, c2h4A0V7, c29xA007, AbstractC480029j.A08(c2h4A0V7, 2132030591), false));
                c1gbA05 = AbstractC165607oQ.A0Z(A06(c2h4A0V7, c29xA007, AbstractC480029j.A08(c2h4A0V7, 2132023052)), c41681s67, c2h4A0V7, c29xA0O);
            } else {
                C29X c29xA008 = C61672qw.A00(C61672qw.A00(null, num2, 49.0f, 0), C0RG.A04, 1.0f, 0);
                C29X c29xA009 = C61672qw.A00(C61672qw.A00(null, num2, 49.0f, 0), C0RG.A03, 1.0f, 0);
                C29X c29xA0T4 = AbstractC22360AkL.A0T(AbstractC165637oT.A0O(C61672qw.A00(null, num2, 100.0f, 0), num, 10.0d, 0), 0, jA03);
                C41681s6 c41681s68 = c2h4.A00;
                C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s68);
                c2h4A0V8.A00(A05(fbUserSession, cxk, c27614Cyd, c45907LmD, c27658CzT, c2h4A0V8, c29xA008, AbstractC480029j.A08(c2h4A0V8, 2132030591), false));
                c1gbA05 = AbstractC165607oQ.A0c(A06(c2h4A0V8, c29xA009, AbstractC480029j.A08(c2h4A0V8, 2132023052)), c41681s68, c2h4A0V8, c29xA0T4);
            }
        } else {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (mobileConfigUnsafeContext.BGD(36874914170470870L).equals("play")) {
                i = 2132023054;
            } else {
                i = 2132030590;
                if (mobileConfigUnsafeContext.BGD(36874914170470870L).equals("play_on_facebook")) {
                    strA08 = AbstractC480029j.A08(c2h4, 2132030590);
                    z2 = false;
                }
                c1gbA05 = A05(fbUserSession, cxk, c27614Cyd, c45907LmD, c27658CzT, c2h4, AbstractC165637oT.A0O(AbstractC165637oT.A0P(null, C0RG.A00, 0), num, 10.0d, 0), strA08, z2);
            }
            strA08 = AbstractC480029j.A08(c2h4, i);
            z2 = true;
            c1gbA05 = A05(fbUserSession, cxk, c27614Cyd, c45907LmD, c27658CzT, c2h4, AbstractC165637oT.A0O(AbstractC165637oT.A0P(null, C0RG.A00, 0), num, 10.0d, 0), strA08, z2);
        }
        c2h4.A00(c1gbA05);
    }

    public static final boolean A0D(C2JG c2jg) {
        CharSequence charSequenceA0j = AbstractC22352AkD.A0j(c2jg);
        return AbstractC18130li.A0V(charSequenceA0j, "[DEVELOPER_NAME]", false) && AbstractC18130li.A0V(charSequenceA0j, "[DEVELOPER_PRIVACY_POLICY]", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00d4  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C45907LmD c45907LmD;
        Context contextA00;
        Exception exc;
        String str;
        boolean z;
        boolean z2;
        C28u c28u;
        EnumC49622Gn enumC49622Gn;
        C26T c26tA0L;
        String strA0t;
        C24750yX.A0G(c479229a, 0);
        C48215Mw4 c48215Mw4 = this.A09;
        if (c48215Mw4 != null && (c45907LmD = c48215Mw4.A0C) != null) {
            C27614Cyd c27614Cyd = (C27614Cyd) AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 82423);
            C27658CzT c27658CzT = (C27658CzT) AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 82929);
            CXK cxk = (CXK) AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 82930);
            C26735Cii c26735Cii = (C26735Cii) AbstractC272018e.A05(82931);
            FbUserSession fbUserSession = this.A04;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36311964216660122L);
            try {
                String strA0t2 = c45907LmD.A0t(76736969);
                if (strA0t2 == null) {
                    return AbstractC22352AkD.A0P();
                }
                C2JG c2jgA00 = C2JB.A00(c479229a, new C29103DnC(strA0t2, 1));
                C2JG c2jgA002 = C2JB.A00(c479229a, new C50366OOc(c45907LmD, 35));
                C2JG c2jgA003 = C2JB.A00(c479229a, new C50366OOc(c45907LmD, 34));
                C2JG c2jgA004 = C2JB.A00(c479229a, new C50366OOc(c45907LmD, 33));
                C1075453g c1075453gA00 = C5EN.A00(c479229a, C29138Dnl.A00);
                if (!mobileConfigUnsafeContext.Ac4(36311964217905313L)) {
                    z = mobileConfigUnsafeContext.Ac4(36311964218232998L);
                }
                if (!mobileConfigUnsafeContext.Ac4(36311964217970850L)) {
                    z2 = mobileConfigUnsafeContext.Ac4(36311964218364072L);
                }
                boolean z3 = (mobileConfigUnsafeContext.Ac4(36311964218036387L) || mobileConfigUnsafeContext.Ac4(36311964218298535L)) ? false : true;
                C29X c29xA00 = C29X.A02;
                if (!z) {
                    c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC165617oR.A06());
                }
                C29979E3u c29979E3uA00 = C29979E3u.A00(c27658CzT, c1075453gA00, this, c45907LmD, 6);
                Integer num = C0RG.A00;
                C50192Ix c50192Ix = new C50192Ix(num, c29979E3uA00);
                if (c29xA00 == c29xA00) {
                    c29xA00 = null;
                }
                C29X c29xA0d = AbstractC165607oQ.A0d(c29xA00, c50192Ix);
                if (z3) {
                    c29xA0d = AbstractC22362AkN.A0f(c29xA0d, num, AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f180007));
                }
                if (z) {
                    c28u = null;
                    enumC49622Gn = EnumC49622Gn.FLEX_END;
                } else {
                    c28u = C28u.CENTER;
                    enumC49622Gn = EnumC49622Gn.CENTER;
                }
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                if (z2) {
                    c26tA0L = null;
                } else {
                    C23416B7l c23416B7lA0w = c45907LmD.A0w();
                    Uri uriA04 = (c23416B7lA0w == null || (strA0t = c23416B7lA0w.A0t(342500292)) == null) ? Uri.EMPTY : C0C4.A04(strA0t);
                    C28u c28u2 = z ? C28u.CENTER : C28u.STRETCH;
                    EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
                    C29X c29xA0I = AbstractC22361AkM.A0I(null);
                    C41681s6 c41681s62 = c2h4A0V.A00;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                    C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
                    c53eA0L.A2P(uriA04);
                    c53eA0L.A2T(this.A05);
                    c53eA0L.A0a(90.0f);
                    c53eA0L.A0p(90.0f);
                    AbstractC22358AkJ.A19(c53eA0L, AbstractC165607oQ.A0E(), C53V.A05);
                    AbstractC22356AkH.A1B(c53eA0L, c2h4A0V2);
                    c26tA0L = C2H5.A0L(c41681s62, c2h4A0V2, c29xA0I, c28u2, enumC49622Gn2);
                }
                c2h4A0V.A00(c26tA0L);
                if (z) {
                    C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0P(null, 16.0d, 0), num, AbstractC480329m.A00(c2h4A0V).getDrawable(C01903.bottom_sheet_background_tos), 2);
                    C41681s6 c41681s63 = c2h4A0V.A00;
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                    A0C(fbUserSession, c26735Cii, cxk, c27614Cyd, c45907LmD, c27658CzT, c479229a, c2h4A0V3, c2jgA00, c2jgA002, c2jgA003, c2jgA004, zAc4);
                    c2h4A0V.A00(C2H5.A0B(c41681s63, c2h4A0V3, c29xA01));
                } else {
                    A0C(fbUserSession, c26735Cii, cxk, c27614Cyd, c45907LmD, c27658CzT, c479229a, c2h4A0V, c2jgA00, c2jgA002, c2jgA003, c2jgA004, zAc4);
                }
                return C2H5.A0L(c41681s6, c2h4A0V, c29xA0d, c28u, enumC49622Gn);
            } catch (C13850cW unused) {
                contextA00 = AbstractC480329m.A00(c479229a);
                exc = null;
                str = "Context-based objects are destroyed and proper initialization for late init var is skipped";
                A0B(contextA00, exc, str);
                return AbstractC22352AkD.A0P();
            } catch (NullPointerException unused2) {
                contextA00 = AbstractC480329m.A00(c479229a);
                exc = null;
                str = "Context-based objects are destroyed and accessing them would throw NPE";
                A0B(contextA00, exc, str);
                return AbstractC22352AkD.A0P();
            }
        }
        return AbstractC22352AkD.A0P();
    }
}
