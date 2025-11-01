package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.LsU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46159LsU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public N1S A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C46193Lt3 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C48026MsJ A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C46159LsU() {
        super("AccountLoginRootComponent");
    }

    public static AbstractC63432tz A05(FbUserSession fbUserSession, C41681s6 c41681s6, C46907MVu c46907MVu, EnumC46575MGc enumC46575MGc, float f) {
        if (!c46907MVu.A0A) {
            return AbstractC44814L6t.A0N(c41681s6).A00;
        }
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A01.A03 = c46907MVu.A03;
        bzlA05.A2R(enumC46575MGc);
        bzlA05.A2P(2132017806);
        bzlA05.A2A("create_account_button");
        bzlA05.A0s(f);
        bzlA05.A0r(0.0f);
        AbstractC22354AkF.A1H(bzlA05, c41681s6, C46159LsU.class, "AccountLoginRootComponent", 1782726174);
        return bzlA05.A2N();
    }

    public static AbstractC63432tz A06(C41681s6 c41681s6, C46907MVu c46907MVu, float f) {
        String str = c46907MVu.A04;
        if (TextUtils.isEmpty(str)) {
            return AbstractC44814L6t.A0N(c41681s6).A00;
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A28("android.view.View");
        c2heA05.A2p(c46907MVu.A03);
        c2heA05.A2q(str);
        c2heA05.A2A("error_field");
        c2heA05.A0s(0.0f);
        c2heA05.A0r(f);
        return AbstractC44815L6u.A0L(c2heA05);
    }

    public static C25456Bwu A07(FbUserSession fbUserSession, C41681s6 c41681s6, C46907MVu c46907MVu, float f) {
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A01.A03 = c46907MVu.A03;
        bzlA05.A2R(EnumC46575MGc.FLAT);
        bzlA05.A2P(2132017807);
        bzlA05.A2A("forgot_password_button");
        bzlA05.A0s(f);
        bzlA05.A0r(0.0f);
        AbstractC22354AkF.A1H(bzlA05, c41681s6, C46159LsU.class, "AccountLoginRootComponent", 1415173789);
        return bzlA05.A2N();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C25456Bwu A08(FbUserSession fbUserSession, C41681s6 c41681s6, C46907MVu c46907MVu, float f) {
        boolean z;
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A01.A03 = c46907MVu.A03;
        bzlA05.A2R(EnumC46575MGc.PRIMARY);
        bzlA05.A2P(2132017810);
        C48026MsJ c48026MsJ = c46907MVu.A01;
        if (AbstractC44814L6t.A1Y(c48026MsJ.A02.A00) || AbstractC44814L6t.A1Y(c48026MsJ.A01.A00) || c46907MVu.A06) {
            z = false;
        } else {
            z = true;
            if (c46907MVu.A05) {
            }
        }
        bzlA05.A01.A06 = z;
        bzlA05.A29("login_button");
        bzlA05.A2A("login_button");
        bzlA05.A0s(f);
        bzlA05.A0r(0.0f);
        AbstractC22354AkF.A1H(bzlA05, c41681s6, C46159LsU.class, "AccountLoginRootComponent", -855949748);
        return bzlA05.A2N();
    }

    public static C38691IVg A09(FbUserSession fbUserSession, C41681s6 c41681s6, C46907MVu c46907MVu, String str, C40879JWh c40879JWh, PopupWindow popupWindow, float f, float f2, @Prop(optional = true) N1S n1s) {
        IJW ijwA05 = C38691IVg.A05(c41681s6);
        MigColorScheme migColorScheme = c46907MVu.A03;
        C38691IVg c38691IVg = ijwA05.A01;
        c38691IVg.A06 = migColorScheme;
        C47743MnS c47743MnS = c46907MVu.A01.A01;
        c38691IVg.A05 = c47743MnS;
        ijwA05.A02.set(0);
        c38691IVg.A0A = true;
        ijwA05.A29("phone_number_email_field");
        ijwA05.A2A("phone_number_email_field");
        ijwA05.A2M(c46907MVu.A09);
        C38691IVg c38691IVg2 = ijwA05.A01;
        c38691IVg2.A00 = 5;
        c38691IVg2.A07 = ((AbstractC88894Cm) ijwA05).A02.A0C(2132024875);
        ijwA05.A0s(f);
        ijwA05.A0r(f2);
        ijwA05.A01.A03 = c41681s6.A0E(C46159LsU.class, "AccountLoginRootComponent", 1874929519);
        Context context = c41681s6.A0C;
        context.getApplicationContext();
        ijwA05.A01.A01 = new ViewOnFocusChangeListenerC48820NbX(popupWindow, c40879JWh);
        context.getApplicationContext();
        K0K k0k = new K0K(popupWindow, 3);
        C38691IVg c38691IVg3 = ijwA05.A01;
        c38691IVg3.A02 = k0k;
        c38691IVg3.A09 = true;
        C38691IVg c38691IVgA2N = ijwA05.A2N();
        if (!AbstractC29281Ij.A0A(str) && AbstractC29281Ij.A0A(c47743MnS.A00)) {
            if (str != null) {
                c47743MnS.A00 = str;
            }
            if (n1s != null) {
                n1s.A01(c47743MnS.A00.trim());
            }
        }
        return c38691IVgA2N;
    }

    public static C46157LsS A0A(C41681s6 c41681s6, C46907MVu c46907MVu, float f) {
        C46133Lrn c46133LrnA05 = C46157LsS.A05(c41681s6);
        MigColorScheme migColorScheme = c46907MVu.A03;
        C46157LsS c46157LsS = c46133LrnA05.A01;
        c46157LsS.A04 = migColorScheme;
        c46133LrnA05.A2P(c46907MVu.A01.A02);
        c46157LsS.A06 = "password_field_tag";
        c46133LrnA05.A29("password_field");
        c46133LrnA05.A2A("password_field");
        c46133LrnA05.A2O(2132030083);
        c46133LrnA05.A01.A00 = 6;
        c46133LrnA05.A0s(f);
        c46133LrnA05.A0r(0.0f);
        c46133LrnA05.A01.A02 = c41681s6.A0E(C46159LsU.class, "AccountLoginRootComponent", 1196116736);
        C89744Gn c89744GnA0E = c41681s6.A0E(C46159LsU.class, "AccountLoginRootComponent", 96515278);
        C46157LsS c46157LsS2 = c46133LrnA05.A01;
        c46157LsS2.A01 = c89744GnA0E;
        c46157LsS2.A08 = true;
        return C46133Lrn.A06(c46133LrnA05);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0413  */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v6, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r7v6, types: [X.0DK] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        C26u c26uA01;
        C2H9 c2h9A2N;
        float f;
        int iA01;
        C1GB c1gbA07;
        C58517TKn c58517TKn;
        String str;
        ?? A00;
        C46166Lsb c46166Lsb = (C46166Lsb) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        AbstractC48665NFq abstractC48665NFq = this.A05;
        String str2 = this.A08;
        boolean z = this.A09;
        boolean z2 = this.A0B;
        boolean z3 = this.A0A;
        boolean z4 = this.A0C;
        String str3 = this.A07;
        C48026MsJ c48026MsJ = this.A04;
        MigColorScheme migColorScheme = this.A06;
        C46193Lt3 c46193Lt3 = this.A03;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A00;
        N1S n1s = this.A02;
        C40879JWh c40879JWh = c46166Lsb.A03;
        PopupWindow popupWindow = c46166Lsb.A01;
        Context context = c41681s6.A0C;
        C46890MUw c46890MUw = (C46890MUw) AbstractC272018e.A07(context, 132699);
        int size = View.MeasureSpec.getSize(i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(2132344973);
        boolean zA1W = AbstractC165627oS.A1W(dimensionPixelSize, size);
        boolean z5 = dimensionPixelSize > size;
        C46907MVu c46907MVu = new C46907MVu();
        c46907MVu.A03 = migColorScheme;
        c46907MVu.A02 = abstractC48665NFq;
        c46907MVu.A04 = str2;
        c46907MVu.A07 = z5;
        c46907MVu.A08 = zA1W;
        c46907MVu.A05 = z;
        c46907MVu.A09 = z2;
        c46907MVu.A06 = z3;
        c46907MVu.A0A = z4;
        c46907MVu.A01 = c48026MsJ;
        c46907MVu.A00 = c46193Lt3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        EnumC45451zD.A03.A00();
        int iA02 = AbstractC22353AkE.A02();
        int iA00 = AbstractC22353AkE.A00();
        EnumC45451zD.A07.A00();
        int iA002 = EnumC45451zD.A09.A00();
        EnumC46575MGc enumC46575MGc = EnumC46575MGc.SECONDARY;
        if (c46907MVu.A08) {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, EnumC45451zD.A06, anonymousClass277, size);
            float f2 = iA002;
            c26uA01.A2P(A09(fbUserSession, c41681s6, c46907MVu, str3, c40879JWh, popupWindow, iA00, f2, n1s));
            AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
            anonymousClass273A05.A19(1);
            anonymousClass273A05.A1C(1);
            anonymousClass273A05.A0K();
            anonymousClass273A05.A15(c46907MVu.A03.Aw9());
            anonymousClass273A05.A1s(anonymousClass277, 0.0f);
            anonymousClass273A05.A1s(anonymousClass277A0V, 0.0f);
            c26uA01.A2P(anonymousClass273A05.A00);
            c26uA01.A2P(A0A(c41681s6, c46907MVu, f2));
            float f3 = iA02;
            c26uA01.A2P(A06(c41681s6, c46907MVu, f3));
            AbstractC22352AkD.A1G(C26D.A01(c41681s6, null, 0), c26uA01);
            c26uA01.A2P(A08(fbUserSession, c41681s6, c46907MVu, f3));
            AbstractC44815L6u.A1H(c26uA01, A07(fbUserSession, c41681s6, c46907MVu, f3), c41681s6);
            c1gbA07 = A05(fbUserSession, c41681s6, c46907MVu, enumC46575MGc, f3);
        } else {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
            AnonymousClass277 anonymousClass277A0V2 = AbstractC44815L6u.A0V(c26uA01, EnumC45451zD.A06, anonymousClass2772, size);
            C46193Lt3 c46193Lt32 = c46907MVu.A00;
            NKn nKn = (NKn) c46890MUw.A04.get();
            boolean z6 = false;
            if (NKn.A00(nKn) && !NKn.A01(nKn) && NKn.A00(nKn) && !NKn.A01(nKn) && ((C44955LEa) nKn.A01.get()).A03(MJG.A0V, true) >= 1) {
                z6 = true;
            }
            C49302Fg c49302FgA2N = null;
            if (z6) {
                String strA0B = AbstractC36435HSq.A13(((C41758Jn3) c46890MUw.A03.get()).A04).A0B();
                if ((strA0B == null ? EnumC46643MIz.UNKNOWN : AbstractC44814L6t.A0h(EnumC46643MIz.class, EnumC46643MIz.UNKNOWN, strA0B)) == EnumC46643MIz.MESSENGER_BANNER_ONLY) {
                    FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c46890MUw.A01);
                    C28051Cd c28051Cd = JK7.A0A;
                    if (!fbSharedPreferencesA0Q.Ac7(c28051Cd, false)) {
                        if (c46193Lt32.getContext() != null) {
                            if (!c46193Lt32.A0K) {
                                C48648NEk c48648NEk = (C48648NEk) c46193Lt32.A0X.get();
                                C0M4 c0m4 = c46193Lt32.A0j;
                                c48648NEk.A01(EnumC40074Izo.A01, "msgr_login_page", null, AbstractC36435HSq.A13(c0m4).A07(), AbstractC36435HSq.A13(c0m4).A06(), true, AbstractC36435HSq.A13(c0m4).A0G());
                            }
                            c46193Lt32.A0K = true;
                            ((C41758Jn3) c46193Lt32.A0Y.get()).A03(EnumC40074Izo.A01, c46193Lt32.A03, C0RG.A00, "msgr_login_page");
                        }
                        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                        c2heA05.A2p(ECF.A0v(c46890MUw.A00));
                        c2heA05.A2v(false);
                        C40806JTh c40806JTh = (C40806JTh) c46890MUw.A02.get();
                        C37178Hjw c37178Hjw = new C37178Hjw(0, context, fbUserSession, c40806JTh);
                        ?? A0M = AbstractC44812L6r.A0M(context);
                        C0M4 c0m42 = c40806JTh.A01;
                        boolean zAc7 = C18N.A0Q(c0m42).Ac7(c28051Cd, false);
                        C0M4 c0m43 = c40806JTh.A04;
                        String strA00 = C58517TKn.A00((C58517TKn) c0m43.get(), zAc7 ? AbstractC36434HSp.A00(335) : "banner_link");
                        if (C18N.A0Q(c0m42).Ac7(c28051Cd, false)) {
                            A0M.A03(C58517TKn.A00((C58517TKn) c0m43.get(), "other_prefill_sources_text"));
                            C48648NEk c48648NEk2 = (C48648NEk) c40806JTh.A02.get();
                            C0M4 c0m44 = c40806JTh.A05;
                            c48648NEk2.A01(EnumC40074Izo.A0B, "", null, AbstractC36435HSq.A13(c0m44).A07(), ((C41758Jn3) c40806JTh.A03.get()).A01(), true, AbstractC36435HSq.A13(c0m44).A0G());
                        } else {
                            int iIntValue = ((C41758Jn3) c40806JTh.A03.get()).A02().intValue();
                            if (iIntValue == 0) {
                                c58517TKn = (C58517TKn) c0m43.get();
                                str = "banner_text";
                            } else if (iIntValue == 1) {
                                String strTrim = C58517TKn.A00((C58517TKn) c0m43.get(), "banner_text_token_tos").trim();
                                if (strTrim == null) {
                                    strTrim = "";
                                }
                                Spanned spannedFromHtml = Html.fromHtml(strTrim);
                                A00 = new SpannableString(spannedFromHtml);
                                for (URLSpan uRLSpan : (URLSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), URLSpan.class)) {
                                    int spanStart = spannedFromHtml.getSpanStart(uRLSpan);
                                    int spanEnd = spannedFromHtml.getSpanEnd(uRLSpan);
                                    A00.removeSpan(uRLSpan);
                                    A00.setSpan(new C37178Hjw(1, context, uRLSpan, c40806JTh), spanStart, spanEnd, 33);
                                }
                                A0M.A03(A00);
                            } else if (iIntValue == 2) {
                                c58517TKn = (C58517TKn) c0m43.get();
                                str = "banner_text_consent";
                            }
                            A00 = C58517TKn.A00(c58517TKn, str);
                            A0M.A03(A00);
                        }
                        A0M.A05(c37178Hjw, 33);
                        A0M.A03(" ");
                        A0M.A03(strA00);
                        A0M.A01();
                        c2heA05.A2q(A0M.A00());
                        c2heA05.A2o(C29T.A05);
                        c2heA05.A2V();
                        c2heA05.A2Q();
                        c2heA05.A10(12.0f);
                        c2h9A2N = c2heA05.A2N();
                    }
                    AbstractC44815L6u.A1H(c26uA01, c2h9A2N, c41681s6);
                    f = iA00;
                    iA01 = AnonymousClass001.A01(c46907MVu.A02.A01(128, new C47922MqX(C0RG.A0C, 97), new C47922MqX(C0RG.A01, 64)));
                    if (!c46907MVu.A07) {
                        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                        c49312FhA05.A2S(AbstractC47244Mer.A00(context, c46907MVu.A03));
                        c49312FhA05.A1s(anonymousClass2772, f);
                        c49312FhA05.A1s(anonymousClass277A0V2, f);
                        c49312FhA05.A0a(iA01);
                        c49302FgA2N = c49312FhA05.A2N();
                    }
                    AbstractC44815L6u.A1H(c26uA01, c49302FgA2N, c41681s6);
                    float f4 = iA002;
                    c26uA01.A2P(A09(fbUserSession, c41681s6, c46907MVu, str3, c40879JWh, popupWindow, f, f4, n1s));
                    AnonymousClass273 anonymousClass273A052 = AnonymousClass271.A05(c41681s6);
                    anonymousClass273A052.A19(1);
                    anonymousClass273A052.A1C(1);
                    anonymousClass273A052.A0K();
                    anonymousClass273A052.A15(c46907MVu.A03.Aw9());
                    anonymousClass273A052.A1s(anonymousClass2772, 0.0f);
                    anonymousClass273A052.A1s(anonymousClass277A0V2, 0.0f);
                    c26uA01.A2P(anonymousClass273A052.A00);
                    c26uA01.A2P(A0A(c41681s6, c46907MVu, f4));
                    float f5 = iA02;
                    c26uA01.A2P(A06(c41681s6, c46907MVu, f5));
                    AbstractC22352AkD.A1G(C26D.A01(c41681s6, null, 0), c26uA01);
                    c26uA01.A2P(A08(fbUserSession, c41681s6, c46907MVu, f5));
                    c26uA01.A2P(A05(fbUserSession, c41681s6, c46907MVu, enumC46575MGc, f5));
                    c1gbA07 = A07(fbUserSession, c41681s6, c46907MVu, f5);
                }
            } else {
                c2h9A2N = null;
                AbstractC44815L6u.A1H(c26uA01, c2h9A2N, c41681s6);
                f = iA00;
                iA01 = AnonymousClass001.A01(c46907MVu.A02.A01(128, new C47922MqX(C0RG.A0C, 97), new C47922MqX(C0RG.A01, 64)));
                if (!c46907MVu.A07 && iA01 != 0) {
                    C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA052.A2S(AbstractC47244Mer.A00(context, c46907MVu.A03));
                    c49312FhA052.A1s(anonymousClass2772, f);
                    c49312FhA052.A1s(anonymousClass277A0V2, f);
                    c49312FhA052.A0a(iA01);
                    c49302FgA2N = c49312FhA052.A2N();
                }
                AbstractC44815L6u.A1H(c26uA01, c49302FgA2N, c41681s6);
                float f42 = iA002;
                c26uA01.A2P(A09(fbUserSession, c41681s6, c46907MVu, str3, c40879JWh, popupWindow, f, f42, n1s));
                AnonymousClass273 anonymousClass273A0522 = AnonymousClass271.A05(c41681s6);
                anonymousClass273A0522.A19(1);
                anonymousClass273A0522.A1C(1);
                anonymousClass273A0522.A0K();
                anonymousClass273A0522.A15(c46907MVu.A03.Aw9());
                anonymousClass273A0522.A1s(anonymousClass2772, 0.0f);
                anonymousClass273A0522.A1s(anonymousClass277A0V2, 0.0f);
                c26uA01.A2P(anonymousClass273A0522.A00);
                c26uA01.A2P(A0A(c41681s6, c46907MVu, f42));
                float f52 = iA02;
                c26uA01.A2P(A06(c41681s6, c46907MVu, f52));
                AbstractC22352AkD.A1G(C26D.A01(c41681s6, null, 0), c26uA01);
                c26uA01.A2P(A08(fbUserSession, c41681s6, c46907MVu, f52));
                c26uA01.A2P(A05(fbUserSession, c41681s6, c46907MVu, enumC46575MGc, f52));
                c1gbA07 = A07(fbUserSession, c41681s6, c46907MVu, f52);
            }
        }
        c26uA01.A2P(c1gbA07);
        c22826AsKA0O.A2R(c26uA01.A00);
        c22826AsKA0O.A2A("unified_login_root");
        return c22826AsKA0O.A2N();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        C41681s6 c41681s6;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -952092468:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c41681s6 = c1gf.A00;
                C46159LsU c46159LsU = (C46159LsU) c4aq;
                C48026MsJ c48026MsJ = c46159LsU.A04;
                N1S n1s = c46159LsU.A02;
                boolean z2 = !c48026MsJ.A00;
                c48026MsJ.A00 = z2;
                if (n1s != null) {
                    ((AccountLoginSegueCredentials) ((AbstractC44967LEr) n1s.A00).A02).A0J = z2;
                    break;
                }
                break;
            case -855949748:
                N1S n1s2 = ((C46159LsU) c89744Gn.A00.A01).A02;
                if (n1s2 != null) {
                    n1s2.A00();
                    return null;
                }
                return null;
            case 96515278:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                int i = ((JRT) obj).A00;
                C46159LsU c46159LsU2 = (C46159LsU) c4aq2;
                boolean z3 = c46159LsU2.A09;
                boolean z4 = c46159LsU2.A0A;
                C48026MsJ c48026MsJ2 = c46159LsU2.A04;
                N1S n1s3 = c46159LsU2.A02;
                if (n1s3 == null || i != 6 || AbstractC44814L6t.A1Y(c48026MsJ2.A02.A00) || AbstractC44814L6t.A1Y(c48026MsJ2.A01.A00) || z4 || z3) {
                    z = false;
                } else {
                    n1s3.A00();
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1196116736:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                String str = ((C47744MnT) obj).A00;
                N1S n1s4 = ((C46159LsU) c4aq3).A02;
                if (n1s4 != null) {
                    String strTrim = str.trim();
                    C46193Lt3 c46193Lt3 = n1s4.A00;
                    ((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0D = strTrim;
                    C28051Cd c28051Cd = C46193Lt3.A0x;
                    if (c46193Lt3.A0F) {
                        c46193Lt3.A0F = false;
                        c46193Lt3.A1d();
                    }
                    if (c46193Lt3.A0H) {
                        c46193Lt3.A0H = false;
                        ((C37931kS) c46193Lt3.A0R.get()).A08(EnumC46611MHt.A07, c46193Lt3.A02);
                        break;
                    }
                }
                break;
            case 1415173789:
                N1S n1s5 = ((C46159LsU) c89744Gn.A00.A01).A02;
                if (n1s5 != null) {
                    C46193Lt3 c46193Lt32 = n1s5.A00;
                    C28051Cd c28051Cd2 = C46193Lt3.A0x;
                    C0M4 c0m4 = c46193Lt32.A0h;
                    AbstractC44815L6u.A1F(c0m4, C18N.A0V(c0m4), 725105460);
                    C0M4 c0m42 = c46193Lt32.A0S;
                    AbstractC44810L6p.A0J(c0m42).A0E(EnumC46611MHt.A0c, null);
                    ((C37931kS) c46193Lt32.A0R.get()).A08(EnumC46611MHt.A05, c46193Lt32.A02);
                    c46193Lt32.A1a();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    NHM.A01(C0RG.A15, TextUtils.isEmpty(((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt32).A02).A0H) ? "" : ((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt32).A02).A0H, mapA0w);
                    NPK npkA0J = AbstractC44810L6p.A0J(c0m42);
                    Preconditions.checkNotNull(c46193Lt32.A03);
                    npkA0J.A0O(EnumC46611MHt.A2I, mapA0w);
                    if (c46193Lt32.A1X() != MGO.A06) {
                        c46193Lt32.A1b(EnumC46585MGs.A0L);
                        return null;
                    }
                    if (c46193Lt32.isAdded()) {
                        c46193Lt32.requireActivity().setResult(-1, AnonymousClass001.A08(ECE.A00(456)));
                        AbstractC22353AkE.A1B(c46193Lt32);
                        return null;
                    }
                }
                return null;
            case 1782726174:
                N1S n1s6 = ((C46159LsU) c89744Gn.A00.A01).A02;
                if (n1s6 != null) {
                    C46193Lt3 c46193Lt33 = n1s6.A00;
                    C28051Cd c28051Cd3 = C46193Lt3.A0x;
                    C0M4 c0m43 = ((C47677MmN) c46193Lt33.A04.get()).A00.A00;
                    C4MQ c4mq = (C4MQ) c0m43.get();
                    C1DO c1do = C1DO.A07;
                    if ((c4mq.AcD(c1do, 18301912210287631L) || ((C4MQ) c0m43.get()).AcD(c1do, 18301912210287631L)) && c46193Lt33.getContext() != null) {
                        Context context = c46193Lt33.getContext();
                        HXU.A00(context);
                        C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        HashMap mapA0w3 = AnonymousClass001.A0w();
                        HashMap mapA0w4 = AnonymousClass001.A0w();
                        new BitSet(0);
                        HashMap mapA01 = C3K5.A01(mapA0w2);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        HashMap mapA0w5 = AnonymousClass001.A0w();
                        mapA0w5.putAll(mapA0w4);
                        L7Y.A02(context, c49946O5fA0M, "com.bloks.www.bloks.caa.reg.playground", arrayListA0t, mapA0w5, mapA0w3, mapA01);
                        return null;
                    }
                    if (c46193Lt33.getContext() != null) {
                        ((C41758Jn3) c46193Lt33.A0Y.get()).A03(EnumC40074Izo.A0C, c46193Lt33.A03, C0RG.A01, "msgr_login_page");
                    }
                    AbstractC44810L6p.A0J(c46193Lt33.A0S).A07(EnumC46611MHt.A2j);
                    C0M4 c0m44 = c46193Lt33.A0R;
                    ((C37931kS) c0m44.get()).A08(EnumC46611MHt.A08, c46193Lt33.A02);
                    Integer num = C0RG.A00;
                    ((C3LI) c46193Lt33.A0c.get()).A01(num);
                    c46193Lt33.A1a();
                    Context context2 = c46193Lt33.getContext();
                    if (context2 != null) {
                        ((C37931kS) c0m44.get()).A05(context2, c46193Lt33.A03, num, "", "", false, false);
                        return null;
                    }
                }
                return null;
            case 1874929519:
                C40718JPl c40718JPl = (C40718JPl) obj;
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf3.A01;
                c41681s6 = c1gf3.A00;
                String str2 = c40718JPl.A01;
                View view = c40718JPl.A00;
                C46166Lsb c46166Lsb = (C46166Lsb) AbstractC165617oR.A0K(c41681s6);
                N1S n1s7 = ((C46159LsU) c4aq4).A02;
                C40879JWh c40879JWh = c46166Lsb.A03;
                PopupWindow popupWindow = c46166Lsb.A01;
                if (n1s7 != null) {
                    n1s7.A01(str2.trim());
                }
                if (popupWindow != null) {
                    if (str2 != null && str2.length() == 0) {
                        c40879JWh.A00(view, popupWindow);
                        break;
                    } else {
                        popupWindow.dismiss();
                        break;
                    }
                }
                break;
            default:
                return null;
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22359AkK.A0N(), "updateState:AccountLoginRootComponent.increaseUiVersion");
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C46166Lsb();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C46166Lsb c46166Lsb = (C46166Lsb) abstractC64162vT;
        PopupWindow popupWindow = null;
        FbUserSession fbUserSession = this.A01;
        N1S n1s = this.A02;
        Object objA05 = AbstractC272018e.A05(132362);
        C40879JWh c40879JWh = (C40879JWh) AbstractC272018e.A05(115294);
        if (n1s != null) {
            C47737MnM c47737MnM = new C47737MnM(n1s);
            Context applicationContext = c41681s6.A0C.getApplicationContext();
            popupWindow = new PopupWindow(applicationContext);
            C48621NCt c48621NCt = (C48621NCt) c40879JWh.A01.get();
            JLM jlm = c40879JWh.A03;
            Object objA052 = AbstractC272018e.A05(100727);
            ListenableFuture listenableFutureA03 = ((C56S) c48621NCt.A00.get()).A03(fbUserSession, true, true);
            C1E6.A0C(c48621NCt.A01, new C35946H8k(0, applicationContext, popupWindow, fbUserSession, c48621NCt, c47737MnM, jlm, objA052), listenableFutureA03);
        }
        c46166Lsb.A01 = popupWindow;
        c46166Lsb.A02 = (C47919MqU) objA05;
        c46166Lsb.A03 = c40879JWh;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A01, Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), this.A07, this.A03, this.A08, this.A02, Boolean.valueOf(this.A0B), this.A05, this.A00, Boolean.valueOf(this.A0C), C18N.A0g(), this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
