package com.facebook.games.nativetos.kcomponents;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC120875mq;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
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
import p000X.AbstractC41831JpM;
import p000X.AbstractC480029j;
import p000X.AbstractC480329m;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass271;
import p000X.AnonymousClass277;
import p000X.BWY;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C1287564u;
import p000X.C1287664v;
import p000X.C133746Pz;
import p000X.C18O;
import p000X.C18P;
import p000X.C1GB;
import p000X.C1H4;
import p000X.C22419AlJ;
import p000X.C23416B7l;
import p000X.C23421B7q;
import p000X.C24750yX;
import p000X.C25285Btm;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27483Cvs;
import p000X.C27614Cyd;
import p000X.C28231Dh;
import p000X.C29009Dkz;
import p000X.C29979E3u;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2H4;
import p000X.C2H5;
import p000X.C2IM;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.C41681s6;
import p000X.C45592LgX;
import p000X.C45907LmD;
import p000X.C479229a;
import p000X.C53C;
import p000X.C53E;
import p000X.C53V;
import p000X.C58472je;
import p000X.C61672qw;
import p000X.C61682qx;
import p000X.C61692qy;
import p000X.C84783ws;
import p000X.EnumC25981CMb;
import p000X.EnumC40079Izt;
import p000X.EnumC41571rt;
import p000X.EnumC46568MFv;
import p000X.EnumC49722Gy;
import p000X.I13;
import p000X.I1T;
import p000X.InterfaceC09350Kg;
import p000X.SY2;

/* loaded from: classes6.dex */
public final class GamingLoginNativeToSProfileCardComponent extends C1H4 {
    public EnumC25981CMb A00;
    public FbUserSession A01;
    public CallerContext A02;
    public C27483Cvs A03;
    public EnumC46568MFv A04;
    public EnumC46568MFv A05;
    public C45907LmD A06;
    public String A07;
    public String A08;
    public Map A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public boolean A0E;
    public boolean A0F;

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(FbUserSession fbUserSession, C27614Cyd c27614Cyd, GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponent, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        if (C29009Dkz.A03(22, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(gamingLoginNativeToSProfileCardComponent, interfaceC09350Kg, 22);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C58472je c58472jeA0G = AbstractC22364AkP.A0G(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C23416B7l c23416B7lA0w = gamingLoginNativeToSProfileCardComponent.A06.A0w();
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, c23416B7lA0w != null ? c23416B7lA0w.A0m() : null, "app_id");
            C06T.A00(c06tA0Q, c27614Cyd.A05, "gaming_user_name");
            C06T.A00(c06tA0Q, c27614Cyd.A04, "gaming_avatar_url");
            C06T.A00(c06tA0Q, c27614Cyd.A03, "gaming_avatar_id");
            C06T.A00(c06tA0Q, gamingLoginNativeToSProfileCardComponent.A00.toString(), "game_orientation");
            C06T.A00(c06tA0Q, String.valueOf(c27614Cyd.A00), "gaming_profile_picture_type");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            graphQlQueryParamSetA0U.A01(c58472jeA0G, "nt_context");
            C84783ws c84783ws = new C84783ws(C23421B7q.class, null, "GamingLoginNativeToSEditGamingProfileComponentQuery", null, "fbandroid", null, -1902161229, 0, 2644459481L, 2644459481L, false, true);
            AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
            objA00 = C29009Dkz.A00(fbUserSession, AbstractC22354AkF.A07(c84783ws), c29009DkzA01);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA00;
        if (abstractC1519679d != null) {
            return abstractC1519679d.A03;
        }
        return null;
    }

    public static final void A06(Context context, Exception exc, String str) {
        C0NH c0nhA0O = C18P.A0O();
        AbstractC22355AkG.A1V((C133746Pz) AbstractC165627oS.A12(context, 49494), AbstractC93744aC.A0k(context.getResources(), 2132023194));
        c0nhA0O.softReport("fb_gaming_login_native_tos_profile_card_component", str, exc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.29W, X.29X, X.Kuv] */
    /* JADX WARN: Type inference failed for: r10v5 */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ?? r10;
        C41681s6 c41681s6;
        Typeface typeface;
        long jA04;
        EnumC49722Gy enumC49722Gy;
        int i;
        float f;
        int i2;
        float f2;
        C1GB c1gbA0J;
        AnonymousClass271 anonymousClass271A0J;
        String strA0t;
        Drawable drawableA07;
        String strA0t2;
        C1287664v c1287664vA01;
        Context contextA00;
        int i3;
        String strA0t3;
        C24750yX.A0G(c479229a, 0);
        Object objA01 = C28231Dh.A01(AbstractC480329m.A00(c479229a), 82423);
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A0F;
        EnumC46568MFv enumC46568MFv = this.A04;
        EnumC46568MFv enumC46568MFv2 = EnumC46568MFv.A04;
        if (enumC46568MFv == enumC46568MFv2) {
            String strA08 = AbstractC480029j.A08(c479229a, 2132022476);
            int iA03 = AbstractC22353AkE.A03(AbstractC480329m.A00(c479229a), EnumC41571rt.A22);
            long jA042 = AbstractC22363AkO.A04(13.0f);
            typeface = Typeface.DEFAULT;
            jA04 = AbstractC165617oR.A04();
            enumC49722Gy = EnumC49722Gy.A04;
            c41681s6 = c479229a.A06;
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, strA08, 0);
            r10 = 0;
            c2imA0h.A2z(null);
            c2imA0h.A2o(iA03);
            AbstractC165637oT.A1D(c479229a, c2imA0h, 0, jA042);
            c2imA0h.A2v(typeface);
            i = -7829368;
            c2imA0h.A2U();
            AbstractC22363AkO.A1K(c479229a, c2imA0h, jA04);
            c2imA0h.A2b(AbstractC22358AkJ.A01(c479229a, jA04));
            AbstractC165627oS.A1L(c2imA0h, null, 0);
            f = 1.0f;
            AbstractC22358AkJ.A1M(c2imA0h, false);
            i2 = Integer.MAX_VALUE;
            c2imA0h.A2T();
            c2imA0h.A33(null);
            AbstractC22361AkM.A1M(c479229a, c2imA0h, jA04);
            f2 = 0.0f;
            c2imA0h.A2S();
            AbstractC165637oT.A1I(c2imA0h, false);
            c2imA0h.A2y(null);
            c1gbA0J = c2imA0h.A2N();
        } else {
            C29Y c29y = C29X.A02;
            r10 = 0;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A1G, C29979E3u.A00(fbUserSession, objA01, this, c479229a, 7)));
            c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132021936);
            int color = AbstractC480329m.A00(c2h4A0V).getColor(C01872._name_removed__res_0x7f1801ba);
            typeface = Typeface.DEFAULT;
            jA04 = AbstractC165617oR.A04();
            enumC49722Gy = EnumC49722Gy.A04;
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, strA082, 0, color);
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, 9221683186994511872L | Float.floatToRawIntBits(13.0f));
            c2imA0Y.A2v(typeface);
            i = -7829368;
            c2imA0Y.A2U();
            AbstractC22363AkO.A1K(c2h4A0V, c2imA0Y, jA04);
            c2imA0Y.A2b(AbstractC22358AkJ.A01(c2h4A0V, jA04));
            AbstractC165627oS.A1L(c2imA0Y, null, 0);
            f = 1.0f;
            AbstractC22358AkJ.A1M(c2imA0Y, false);
            i2 = Integer.MAX_VALUE;
            c2imA0Y.A2T();
            c2imA0Y.A33(null);
            AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
            f2 = 0.0f;
            c2imA0Y.A2S();
            AbstractC165637oT.A1I(c2imA0Y, false);
            c2imA0Y.A2y(null);
            c1gbA0J = AbstractC165617oR.A0J(c2imA0Y.A2N(), c41681s6, c2h4A0V, c29xA0d);
        }
        C25285Btm c25285Btm = null;
        if (this.A04 == enumC46568MFv2) {
            anonymousClass271A0J = r10;
        } else {
            Object objA012 = C28231Dh.A01(AbstractC480329m.A00(c479229a), 82940);
            C29Y c29y2 = C29X.A02;
            C29X c29xA0P = AbstractC22361AkM.A0P(r10, new C22419AlJ(3, this, objA01, fbUserSession, objA012, c479229a));
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            I1T i1tA01 = AbstractC41831JpM.A01(c2h4A0V2.A00);
            i1tA01.A0s(SY2.ABF);
            i1tA01.A0r();
            i1tA01.A0t(EnumC40079Izt.SIZE_20);
            ((I13) i1tA01).A00 = AbstractC22353AkE.A03(AbstractC480329m.A00(c2h4A0V2), EnumC41571rt.A2W);
            anonymousClass271A0J = AbstractC165617oR.A0J(i1tA01.A0T(this.A02), c41681s6, c2h4A0V2, c29xA0P);
        }
        C273418w c273418wA00 = C273518x.A00(132785);
        EnumC46568MFv enumC46568MFv3 = this.A04;
        if (enumC46568MFv3 == enumC46568MFv2) {
            C45592LgX c45592LgXA0z = this.A06.A0z();
            strA0t = c45592LgXA0z != null ? c45592LgXA0z.A0t(-1673917926) : r10;
        } else {
            strA0t = this.A07;
        }
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P((strA0t == null || strA0t.length() == 0) ? Uri.EMPTY : C0C4.A04(strA0t));
        CallerContext callerContext = this.A02;
        c53eA06.A2T(callerContext);
        c53eA06.A0a(40.0f);
        c53eA06.A0p(40.0f);
        AbstractC22358AkJ.A19(c53eA06, AbstractC165607oQ.A0E(), C53V.A05);
        C53C c53cA0E = AbstractC165617oR.A0E(c53eA06);
        if (z) {
            C29X c29xA0L = AbstractC165637oT.A0L(r10, AbstractC165607oQ.A0r(0, AbstractC22357AkI.A06()), 0, AbstractC165627oS.A0B());
            long jA05 = AbstractC22356AkH.A05();
            long jA0G = AbstractC165627oS.A0G();
            C29X c29xA0P2 = AbstractC22361AkM.A0P(AbstractC165637oT.A0P(AbstractC22362AkN.A0Y(c29xA0L, AbstractC22353AkE.A0m(0, jA05), 0, jA0G), C0RG.A00, 0), C29979E3u.A00(objA01, c273418wA00, this, c479229a, 8));
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            C41681s6 c41681s62 = c2h4A0V3.A00;
            C25285Btm c25285Btm2 = new C25285Btm();
            BWY bwy = new BWY(c25285Btm2, c41681s62, 0, 0);
            bwy.A01 = c25285Btm2;
            bwy.A00 = c41681s62;
            C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, 0);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            Context contextA002 = AbstractC480329m.A00(c2h4A0V3);
            EnumC41571rt enumC41571rt = EnumC41571rt.A01;
            C41611rx c41611rx = C41601rw.A02;
            c1287564uA0K.A08(anonymousClass277, c41611rx.A03(contextA002, enumC41571rt));
            c1287564uA0K.A02(8.0f);
            c1287564uA0K.A07(anonymousClass277, f);
            bwy.A1U(c1287564uA0K.A01());
            bwy.A01.A00 = AbstractC22352AkD.A01(bwy, 8.0f);
            bwy.A01.A01 = AbstractC480329m.A00(c2h4A0V3).getColor(C01872._name_removed__res_0x7f1801b3);
            bwy.A0R();
            bwy.A22(anonymousClass277, 0);
            bwy.A0D();
            c2h4A0V3.A00(bwy.A01);
            C29X c29xA00 = C61672qw.A00(null, C0RG.A01, f, 1);
            C2H4 c2h4A0O = AbstractC22360AkL.A0O(c53cA0E, c41681s62);
            C29X c29xA002 = C61682qx.A00(null, C0RG.A0E, 0, jA0G);
            C41681s6 c41681s63 = c2h4A0O.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            if (enumC46568MFv3 == enumC46568MFv2) {
                C45592LgX c45592LgXA0z2 = this.A06.A0z();
                strA0t3 = c45592LgXA0z2 != null ? c45592LgXA0z2.A0t(1331805594) : null;
            } else {
                strA0t3 = this.A08;
            }
            int iA01 = c41611rx.A01(AbstractC480329m.A00(c2h4A0V4));
            long jA043 = AbstractC22363AkO.A04(17.0f);
            Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c2h4A0V4.A00, strA0t3, 0, iA01);
            AbstractC165637oT.A1D(c2h4A0V4, c2imA0Y2, 0, jA043);
            c2imA0Y2.A2v(typefaceCreate);
            c2imA0Y2.A2n(i);
            AbstractC22363AkO.A1K(c2h4A0V4, c2imA0Y2, jA04);
            c2imA0Y2.A2b(AbstractC22358AkJ.A01(c2h4A0V4, jA04));
            c2imA0Y2.A30(null);
            c2imA0Y2.A2k(0);
            c2imA0Y2.A31(enumC49722Gy);
            AbstractC22358AkJ.A1M(c2imA0Y2, false);
            c2imA0Y2.A2l(i2);
            c2imA0Y2.A33(null);
            AbstractC22361AkM.A1M(c2h4A0V4, c2imA0Y2, jA04);
            c2imA0Y2.A2Z(f2);
            AbstractC165637oT.A1I(c2imA0Y2, false);
            AbstractC165627oS.A1K(c2h4A0V4, c2imA0Y2);
            AbstractC165627oS.A1H(AbstractC22355AkG.A0I(c1gbA0J, c41681s63, c2h4A0V4, c29xA002), c41681s62, c2h4A0O, c2h4A0V3, c29xA00);
            I1T i1tA012 = AbstractC41831JpM.A01(c41681s62);
            i1tA012.A0s(SY2.AKe);
            i1tA012.A0r();
            i1tA012.A0q();
            ((I13) i1tA012).A00 = c41611rx.A01(AbstractC480329m.A00(c2h4A0V3));
            c2h4A0V3.A00(i1tA012.A0T(callerContext));
            return C2H5.A0f(c41681s6, c2h4A0V3, c29xA0P2);
        }
        EnumC46568MFv enumC46568MFv4 = this.A05;
        boolean zA1W = C18O.A1W(enumC46568MFv4, enumC46568MFv3);
        if (this.A0E) {
            drawableA07 = null;
            if (zA1W) {
                C1287564u c1287564uA0K2 = AbstractC22356AkH.A0K(c41681s6, 0);
                AnonymousClass277 anonymousClass2772 = AnonymousClass277.ALL;
                c1287564uA0K2.A08(anonymousClass2772, AbstractC22353AkE.A03(AbstractC480329m.A00(c479229a), EnumC41571rt.A01));
                c1287564uA0K2.A02(8.0f);
                c1287564uA0K2.A07(anonymousClass2772, f);
                c1287664vA01 = c1287564uA0K2.A01();
                contextA00 = AbstractC480329m.A00(c479229a);
                i3 = C01872._name_removed__res_0x7f1801b4;
            } else {
                c1287664vA01 = null;
                contextA00 = AbstractC480329m.A00(c479229a);
                i3 = C01872._name_removed__res_0x7f180246;
            }
            int color2 = contextA00.getColor(i3);
            C25285Btm c25285Btm3 = new C25285Btm();
            BWY bwy2 = new BWY(c25285Btm3, c41681s6, 0, 0);
            bwy2.A01 = c25285Btm3;
            bwy2.A00 = c41681s6;
            bwy2.A1U(c1287664vA01);
            c25285Btm3.A00 = AbstractC22352AkD.A01(bwy2, 8.0f);
            bwy2.A01.A01 = color2;
            bwy2.A0R();
            bwy2.A0Q();
            bwy2.A0D();
            c25285Btm = bwy2.A01;
            C24750yX.A0C(c25285Btm);
        } else {
            int i4 = C01903.gaming_login_profile_row_not_selected_background;
            if (zA1W) {
                i4 = C01903.gaming_login_profile_row_selected_background;
            }
            drawableA07 = AbstractC480029j.A07(c479229a, i4);
        }
        C29Y c29y3 = C29X.A02;
        C29X c29xA003 = C61682qx.A00(r10, C0RG.A0A, 0, AbstractC165617oR.A05());
        long jA0G2 = AbstractC165627oS.A0G();
        C29X c29xA004 = AbstractC120875mq.A00(C61692qy.A01(AbstractC165637oT.A0L(c29xA003, AbstractC165607oQ.A0r(0, jA0G2), 0, jA0G2), C0RG.A00, drawableA07, 2), enumC46568MFv4 == enumC46568MFv3 ? 0.95f : 1.0f);
        Integer num = C0RG.A01;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61672qw.A00(c29xA004, num, f, 1), C29979E3u.A00(objA01, c273418wA00, this, c479229a, 9), 2);
        C2H4 c2h4A0O2 = AbstractC22360AkL.A0O(c25285Btm, c41681s6);
        C29X c29xA005 = C61672qw.A00(r10, num, f, 1);
        C41681s6 c41681s64 = c2h4A0O2.A00;
        C2H4 c2h4A0O3 = AbstractC22360AkL.A0O(c53cA0E, c41681s64);
        C29X c29xA006 = C61682qx.A00(r10, C0RG.A0E, 0, jA0G2);
        C41681s6 c41681s65 = c2h4A0O3.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        if (enumC46568MFv3 == enumC46568MFv2) {
            C45592LgX c45592LgXA0z3 = this.A06.A0z();
            strA0t2 = c45592LgXA0z3 != null ? c45592LgXA0z3.A0t(1331805594) : null;
        } else {
            strA0t2 = this.A08;
        }
        int iA012 = C41601rw.A02.A01(AbstractC480329m.A00(c2h4A0V5));
        long jA044 = AbstractC22363AkO.A04(14.0f);
        C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c2h4A0V5.A00, strA0t2, 0, iA012);
        AbstractC165637oT.A1D(c2h4A0V5, c2imA0Y3, 1, jA044);
        c2imA0Y3.A2v(typeface);
        c2imA0Y3.A2n(i);
        AbstractC22363AkO.A1K(c2h4A0V5, c2imA0Y3, jA04);
        c2imA0Y3.A2b(AbstractC22358AkJ.A01(c2h4A0V5, jA04));
        c2imA0Y3.A30(r10);
        c2imA0Y3.A2k(0);
        c2imA0Y3.A31(enumC49722Gy);
        AbstractC22358AkJ.A1M(c2imA0Y3, false);
        c2imA0Y3.A2l(i2);
        c2imA0Y3.A33(r10);
        AbstractC22361AkM.A1M(c2h4A0V5, c2imA0Y3, jA04);
        c2imA0Y3.A2Z(f2);
        AbstractC165637oT.A1I(c2imA0Y3, false);
        AbstractC165627oS.A1K(c2h4A0V5, c2imA0Y3);
        AbstractC165627oS.A1I(c1gbA0J, c41681s65, c2h4A0V5, c2h4A0O3, c29xA006);
        AbstractC22353AkE.A1J(c41681s64, c2h4A0O3, c2h4A0O2, c29xA005);
        return AbstractC165607oQ.A0c(anonymousClass271A0J, c41681s6, c2h4A0O2, c29xA0W);
    }
}
