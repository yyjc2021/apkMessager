package p000X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.dialtone.switcher.DialtoneManualSwitcher;
import com.facebook.dialtone.switcher.DialtoneManualSwitcherNuxRedesignActivity;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.resources.p103ui.FbToggleButton;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.AbstractMap;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.JuN */
/* loaded from: classes8.dex */
public final class C42039JuN {
    public Context A00;
    public ViewStub A01;
    public C4EB A02;
    public C49Y A03;
    public DialtoneManualSwitcher A04;
    public JPW A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C5HQ A0S;
    public String A0T;
    public Set A0U;
    public boolean A0V;
    public static final Set A0X = AnonymousClass001.A0y(new String[]{"zero_state", "freemium_models_banner", "freemium_models_fup_banner", "manual_switcher_mode", "autoflex_banner", "special_pricing_free_photo_banner", "special_pricing_free_photo_video_banner", "wifi_banner", "zorp_paid_mode_banner", "autoflex_paid_mode_banner", "autoflex_paid_mode_banner_b4o"});
    public static final CallerContext A0W = CallerContext.A0B("DialtoneManualSwitcherController");

    public static C39293IlR A00(C42039JuN c42039JuN, String str, String str2) {
        boolean z = false;
        boolean z2 = true;
        if (str2 != null) {
            z = true;
            z2 = false;
        }
        C39293IlR c39293IlR = new C39293IlR(str2, z, z2);
        c39293IlR.A01 = ECG.A18(new String[]{"zero_rating_state_changed_received", "on_screen_load"});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA01 = A01(c42039JuN);
        C36881iW c36881iWA0b = C18N.A0b(c42039JuN.A0R);
        C24750yX.A0G(c36881iWA0b, 0);
        c39293IlR.A00 = str;
        c39293IlR.A01();
        c39293IlR.A02(c36881iWA0b, str);
        if (strA01 != null) {
            c39293IlR.A5J("location", strA01);
        }
        return c39293IlR;
    }

    public static String A01(C42039JuN c42039JuN) {
        ComponentCallbacks2 componentCallbacks2A0C = AbstractC93754aD.A0C(c42039JuN.A08);
        if (componentCallbacks2A0C instanceof InterfaceC83863v3) {
            return ((InterfaceC83863v3) componentCallbacks2A0C).AYw();
        }
        return null;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r23v0 X.JuN) */
    public static synchronized void A02(FbUserSession fbUserSession, C42039JuN c42039JuN) {
        EnumC41571rt enumC41571rt;
        Typeface typeface;
        FbRelativeLayout fbRelativeLayout;
        C0M4 c0m4;
        EnumC41571rt enumC41571rt2;
        Typeface typeface2;
        synchronized (c42039JuN) {
            DialtoneManualSwitcher dialtoneManualSwitcherA0H = c42039JuN.A0H();
            if (dialtoneManualSwitcherA0H != null) {
                C0M4 c0m42 = c42039JuN.A0L;
                if (!AbstractC93734aB.A0t(c0m42).A05("zero_balance_auto_switch")) {
                    AnonymousClass498 anonymousClass498 = (AnonymousClass498) AbstractC272018e.A05(69207);
                    C0M4 c0m43 = c42039JuN.A08;
                    if (AbstractC36438HSt.A1Z(c0m43)) {
                        Resources resources = dialtoneManualSwitcherA0H.getResources();
                        boolean zA06 = AbstractC36437HSs.A0d(dialtoneManualSwitcherA0H).A06();
                        Context context = dialtoneManualSwitcherA0H.getContext();
                        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
                        String strA02 = AbstractC36437HSs.A0d(dialtoneManualSwitcherA0H).A02(fbUserSessionA0N);
                        String strA03 = AbstractC36435HSq.A12(AbstractC36437HSs.A0d(dialtoneManualSwitcherA0H).A01).A03(fbUserSessionA0N, AbstractC76793hO.A00(681), 2132034631);
                        if (zA06) {
                            enumC41571rt2 = EnumC41571rt.A0Z;
                            typeface2 = Typeface.DEFAULT_BOLD;
                        } else {
                            enumC41571rt2 = EnumC41571rt.A07;
                            typeface2 = Typeface.DEFAULT;
                        }
                        DialtoneManualSwitcher.A04(typeface2, dialtoneManualSwitcherA0H, enumC41571rt2, strA02, DialtoneManualSwitcher.A00(dialtoneManualSwitcherA0H), 1.0f);
                        dialtoneManualSwitcherA0H.A0H.setVisibility(8);
                        dialtoneManualSwitcherA0H.A0I.setClickable(true);
                        FbToggleButton fbToggleButton = dialtoneManualSwitcherA0H.A0J;
                        int length = strA03 != null ? strA03.length() : 0;
                        int i = dialtoneManualSwitcherA0H.A01;
                        int i2 = C01882._name_removed__res_0x7f190030;
                        if (length > i) {
                            i2 = C01882._name_removed__res_0x7f1900b9;
                        }
                        fbToggleButton.setTextSize(0, resources.getDimension(i2));
                        int dimensionPixelSize = resources.getDimensionPixelSize(length > dialtoneManualSwitcherA0H.A01 ? 2132344832 : 2132344837);
                        dialtoneManualSwitcherA0H.A0J.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                        dialtoneManualSwitcherA0H.A0J.setChecked(false);
                        dialtoneManualSwitcherA0H.A0J.setVisibility(0);
                        if (AbstractC36437HSs.A0d(dialtoneManualSwitcherA0H).A09()) {
                            DialtoneManualSwitcher.A03(Typeface.DEFAULT, fbUserSessionA0N, dialtoneManualSwitcherA0H, zA06 ? EnumC41571rt.A0Z : EnumC41571rt.A07);
                        } else if (!AbstractC93734aB.A0t(dialtoneManualSwitcherA0H.A0R).A05("special_pricing_free_photo_banner")) {
                            DialtoneManualSwitcher.A07(fbUserSessionA0N, dialtoneManualSwitcherA0H);
                        }
                        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                        AbstractC36440HSv.A0n(resources, gradientDrawableA0c, zA06 ? 6.0f : 2.0f);
                        gradientDrawableA0c.setStroke(2, AbstractC22353AkE.A03(context, zA06 ? EnumC41571rt.A1m : EnumC41571rt.A07));
                        gradientDrawableA0c.setColor(zA06 ? AbstractC22353AkE.A03(context, EnumC41571rt.A1m) : context.getColor(C01872._name_removed__res_0x7f180232));
                        dialtoneManualSwitcherA0H.A0J.setBackgroundDrawable(gradientDrawableA0c);
                        GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
                        AbstractC36440HSv.A0n(resources, gradientDrawableA0c2, zA06 ? 6.0f : 2.0f);
                        gradientDrawableA0c2.setStroke(2, AbstractC22353AkE.A03(context, zA06 ? EnumC41571rt.A1m : EnumC41571rt.A07));
                        gradientDrawableA0c2.setColor(zA06 ? AbstractC22353AkE.A03(context, EnumC41571rt.A1m) : context.getColor(C01872._name_removed__res_0x7f180232));
                        dialtoneManualSwitcherA0H.A0E.setBackground(gradientDrawableA0c2);
                        dialtoneManualSwitcherA0H.setBackgroundColor(context.getColor(C01872._name_removed__res_0x7f180232));
                        if (zA06) {
                            DialtoneManualSwitcher.A0B(dialtoneManualSwitcherA0H);
                        }
                        DialtoneManualSwitcher.A0A(dialtoneManualSwitcherA0H);
                        if (!AbstractC93734aB.A0t(c0m42).A05("dialtone_toggle_nux")) {
                            C18N.A1I(C18P.A0V(c42039JuN.A0C), C18N.A0T(anonymousClass498.A09), false);
                        }
                        Activity activityA0C = AbstractC93754aD.A0C(c0m43);
                        if (AbstractC93734aB.A0t(c0m42).A05("dialtone_toggle_nux") && activityA0C != null) {
                            C0M4 c0m44 = c42039JuN.A0C;
                            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m44);
                            C0K4 c0k4 = anonymousClass498.A09;
                            if (!fbSharedPreferencesA0Q.Ac7(C18N.A0T(c0k4), false)) {
                                Intent intentA0E = C18N.A0E(activityA0C, DialtoneManualSwitcherNuxRedesignActivity.class);
                                intentA0E.setFlags(67108864);
                                if (((C41771sF) c42039JuN.A0D.get()).A0R(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552)), C18M.A00(509))) {
                                    intentA0E = ((HQV) c42039JuN.A0I.get()).Au8(activityA0C, AbstractC10760Rg.A0Z(C33651cP.A1C, C18M.A00(223))).putExtra(MDo.__redex_internal_original_name, C42033JuD.A02("/zero/fb/optin/nux/"));
                                    intentA0E.putExtra("title_bar_is_present", false);
                                    intentA0E.putExtra("hide_dialtone_toggle", true);
                                    C2R7 c2r7 = new C2R7("dialtone_switcher_nux_interstitial_impression");
                                    c2r7.A0E("pigeon_reserved_keyword_module", "dialtone");
                                    c2r7.A0E("carrier_id", C18N.A0b(c42039JuN.A0R).A09(C1O2.NORMAL));
                                    C35291fi c35291fi = (C35291fi) c42039JuN.A0H.get();
                                    if (C37643HuI.A00 == null) {
                                        synchronized (C37643HuI.class) {
                                            if (C37643HuI.A00 == null) {
                                                C37643HuI.A00 = new C37643HuI(c35291fi);
                                            }
                                        }
                                    }
                                    C37643HuI.A00.A03(c2r7);
                                    C18N.A1I(C18P.A0V(c0m44), C18N.A0T(c0k4), true);
                                }
                                AbstractC10200Or.A09(activityA0C, intentA0E);
                            }
                        }
                    } else {
                        Resources resources2 = dialtoneManualSwitcherA0H.getResources();
                        boolean zA062 = AbstractC36437HSs.A0d(dialtoneManualSwitcherA0H).A06();
                        Context context2 = dialtoneManualSwitcherA0H.getContext();
                        FbUserSession fbUserSessionA0N2 = AbstractC22358AkJ.A0N(context2);
                        String strA032 = AbstractC36435HSq.A12(AbstractC36437HSs.A0d(dialtoneManualSwitcherA0H).A01).A03(fbUserSessionA0N2, "flex_banner_data_mode_title_short", 2132022791);
                        String strA033 = AbstractC36435HSq.A12(AbstractC36437HSs.A0d(dialtoneManualSwitcherA0H).A01).A03(fbUserSessionA0N2, AbstractC76793hO.A00(682), 2132034631);
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        C0M4 c0m45 = dialtoneManualSwitcherA0H.A0R;
                        if (!AbstractC93734aB.A0t(c0m45).A05("special_pricing_free_photo_banner")) {
                            dialtoneManualSwitcherA0H.A0H.setVisibility(8);
                        } else if (C18N.A1X(interfaceC90164IoA08, 36310632775746486L)) {
                            strA032 = AbstractC36435HSq.A12(dialtoneManualSwitcherA0H.A0Q).A03(fbUserSessionA0N2, "special_pricing_no_video_banner_text", 2132033355);
                        } else {
                            dialtoneManualSwitcherA0H.A0H.setText(AbstractC36435HSq.A12(dialtoneManualSwitcherA0H.A0Q).A03(fbUserSessionA0N2, "special_pricing_no_video_banner_text", 2132033355));
                            dialtoneManualSwitcherA0H.A0H.setVisibility(0);
                            dialtoneManualSwitcherA0H.A0I.setClickable(false);
                        }
                        if (zA062) {
                            enumC41571rt = EnumC41571rt.A0Z;
                            typeface = Typeface.DEFAULT_BOLD;
                        } else {
                            enumC41571rt = EnumC41571rt.A07;
                            typeface = Typeface.DEFAULT;
                        }
                        DialtoneManualSwitcher.A04(typeface, dialtoneManualSwitcherA0H, enumC41571rt, strA032, DialtoneManualSwitcher.A00(dialtoneManualSwitcherA0H), 1.0f);
                        dialtoneManualSwitcherA0H.A0H.setTextSize(0, DialtoneManualSwitcher.A00(dialtoneManualSwitcherA0H));
                        FbToggleButton fbToggleButton2 = dialtoneManualSwitcherA0H.A0J;
                        int length2 = strA033 != null ? strA033.length() : 0;
                        int i3 = dialtoneManualSwitcherA0H.A01;
                        int i4 = C01882._name_removed__res_0x7f190030;
                        if (length2 > i3) {
                            i4 = C01882._name_removed__res_0x7f1900b9;
                        }
                        fbToggleButton2.setTextSize(0, resources2.getDimension(i4));
                        int dimensionPixelSize2 = resources2.getDimensionPixelSize(length2 > dialtoneManualSwitcherA0H.A01 ? 2132344832 : 2132344837);
                        dialtoneManualSwitcherA0H.A0J.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
                        dialtoneManualSwitcherA0H.A0J.setChecked(true);
                        dialtoneManualSwitcherA0H.A0J.setVisibility(0);
                        if (AbstractC36437HSs.A0d(dialtoneManualSwitcherA0H).A09()) {
                            DialtoneManualSwitcher.A03(Typeface.DEFAULT, fbUserSessionA0N2, dialtoneManualSwitcherA0H, zA062 ? EnumC41571rt.A0Z : EnumC41571rt.A07);
                        } else if (!AbstractC93734aB.A0t(c0m45).A05("special_pricing_free_photo_banner") || C18N.A1X(interfaceC90164IoA08, 36310632775746486L)) {
                            DialtoneManualSwitcher.A07(fbUserSessionA0N2, dialtoneManualSwitcherA0H);
                        }
                        GradientDrawable gradientDrawableA0c3 = AbstractC36435HSq.A0c();
                        EnumC41571rt enumC41571rt3 = zA062 ? EnumC41571rt.A1m : EnumC41571rt.A04;
                        C41611rx c41611rx = C41601rw.A02;
                        AbstractC36436HSr.A0x(context2, gradientDrawableA0c3, enumC41571rt3, c41611rx);
                        AbstractC36440HSv.A0n(resources2, gradientDrawableA0c3, zA062 ? 6.0f : 2.0f);
                        gradientDrawableA0c3.setStroke(2, AbstractC22353AkE.A03(context2, zA062 ? EnumC41571rt.A1m : EnumC41571rt.A07));
                        dialtoneManualSwitcherA0H.A0J.setBackgroundDrawable(gradientDrawableA0c3);
                        GradientDrawable gradientDrawableA0c4 = AbstractC36435HSq.A0c();
                        AbstractC36436HSr.A0x(context2, gradientDrawableA0c4, zA062 ? EnumC41571rt.A1m : EnumC41571rt.A04, c41611rx);
                        AbstractC36440HSv.A0n(resources2, gradientDrawableA0c4, zA062 ? 6.0f : 2.0f);
                        gradientDrawableA0c4.setStroke(2, AbstractC22353AkE.A03(context2, zA062 ? EnumC41571rt.A1m : EnumC41571rt.A07));
                        dialtoneManualSwitcherA0H.A0E.setBackground(gradientDrawableA0c4);
                        dialtoneManualSwitcherA0H.setBackgroundColor(c41611rx.A03(context2, EnumC41571rt.A04));
                        if (zA062) {
                            DialtoneManualSwitcher.A0B(dialtoneManualSwitcherA0H);
                        }
                        DialtoneManualSwitcher.A0A(dialtoneManualSwitcherA0H);
                        if (AbstractC93734aB.A0t(c0m45).A05("banner_touch_target_expansion") && (fbRelativeLayout = (FbRelativeLayout) dialtoneManualSwitcherA0H.findViewById(R.id._name_removed__res_0x7f0b06b3)) != null && ((c0m4 = dialtoneManualSwitcherA0H.A0D) == null || !AbstractC36438HSt.A1Z(c0m4))) {
                            K09 k09A00 = K09.A00(dialtoneManualSwitcherA0H, 17);
                            dialtoneManualSwitcherA0H.A0I.setOnClickListener(k09A00);
                            fbRelativeLayout.setOnClickListener(k09A00);
                        }
                        C0M4 c0m46 = c42039JuN.A0C;
                        FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m46);
                        C0K4 c0k42 = anonymousClass498.A05;
                        if (fbSharedPreferencesA0Q2.AxM(C18N.A0T(c0k42), 0L) == 0) {
                            C48c c48cA0V = C18P.A0V(c0m46);
                            c48cA0V.CkB(C18N.A0T(c0k42), System.currentTimeMillis());
                            c48cA0V.commit();
                        }
                    }
                    A03(fbUserSession, c42039JuN);
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.JuN) */
    public static synchronized void A03(FbUserSession fbUserSession, C42039JuN c42039JuN) {
        C41692Jlt c41692Jlt;
        synchronized (c42039JuN) {
            if (c42039JuN.A04 != null && !AbstractC57752iI.A00(c42039JuN.A0T, "wifi_banner")) {
                C0M4 c0m4 = c42039JuN.A0L;
                if (AbstractC93734aB.A0t(c0m4).A05("autoflex_paid_mode_banner")) {
                    if (AbstractC93734aB.A0t(c0m4).A05("zorp_paid_mode_banner") && AbstractC93734aB.A0t(c0m4).A05("carrier_notification")) {
                        ((C41692Jlt) c42039JuN.A07.get()).A02(c42039JuN.A04.A0E, fbUserSession);
                    } else {
                        if (AbstractC93734aB.A0t(c0m4).A05("autoflex_paid_mode_banner_b4o")) {
                            c41692Jlt = (C41692Jlt) c42039JuN.A07.get();
                            FbButton fbButton = c42039JuN.A04.A0E;
                            synchronized (c41692Jlt) {
                                try {
                                    C41692Jlt.A00(fbButton, c41692Jlt, AbstractC36437HSs.A11(fbButton.getResources(), fbUserSession, AbstractC36435HSq.A12(c41692Jlt.A04), "autoflex_paid_mode_banner_tooltip_b4o", 2132018929));
                                } finally {
                                }
                            }
                        } else {
                            c41692Jlt = (C41692Jlt) c42039JuN.A07.get();
                            FbTextView fbTextView = c42039JuN.A04.A0I;
                            synchronized (c41692Jlt) {
                                try {
                                    C41692Jlt.A00(fbTextView, c41692Jlt, AbstractC36437HSs.A11(fbTextView.getResources(), fbUserSession, AbstractC36435HSq.A12(c41692Jlt.A04), "autoflex_paid_mode_banner_tooltip", 2132018928));
                                } finally {
                                }
                            }
                        }
                    }
                } else if (AbstractC93734aB.A0t(c0m4).A05("carrier_notification")) {
                    ((C41692Jlt) c42039JuN.A07.get()).A02(c42039JuN.A04.A0E, fbUserSession);
                } else if (AbstractC93734aB.A0t(c0m4).A05("monetization_promotion_new_loans")) {
                    C0M4 c0m42 = c42039JuN.A0M;
                    C57256Sjo c57256SjoA03 = C50e.A03(AbstractC36435HSq.A13(c0m42));
                    if (c57256SjoA03 != null && !c57256SjoA03.A00.isEmpty()) {
                        C57256Sjo c57256SjoA032 = C50e.A03(AbstractC36435HSq.A13(c0m42));
                        String str = c57256SjoA032 != null ? c57256SjoA032.A00 : "";
                        C41692Jlt c41692Jlt2 = (C41692Jlt) c42039JuN.A07.get();
                        FbButton fbButton2 = c42039JuN.A04.A0E;
                        synchronized (c41692Jlt2) {
                            try {
                                C41692Jlt.A01(c41692Jlt2, "monetization_promotion_new_loans");
                                C41915Jre c41915JreA00 = C41915Jre.A00(fbButton2.getContext());
                                c41915JreA00.A05(C0RG.A00);
                                c41915JreA00.A00.A07 = str;
                                c41915JreA00.A02(CallerContext.A0B("DialtoneBannerTooltipUtil")).A01(fbButton2);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r16v0 X.JuN) */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03b9 A[Catch: all -> 0x03f7, TRY_LEAVE, TryCatch #0 {, blocks: (B:122:0x001c, B:124:0x0020, B:126:0x0026, B:128:0x0034, B:129:0x003a, B:130:0x003e, B:200:0x0378, B:202:0x038c, B:204:0x0390, B:207:0x03b3, B:209:0x03b9), top: B:227:0x001c, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03ce A[Catch: all -> 0x040b, TryCatch #1 {, blocks: (B:119:0x0003, B:131:0x0044, B:133:0x005a, B:135:0x0072, B:137:0x0086, B:144:0x00c6, B:139:0x009e, B:141:0x00a6, B:143:0x00b6, B:194:0x0335, B:196:0x0341, B:197:0x0343, B:198:0x036d, B:210:0x03c4, B:212:0x03ce, B:213:0x03d1, B:145:0x00ca, B:147:0x00d0, B:148:0x00e6, B:150:0x00f4, B:151:0x011d, B:153:0x0129, B:155:0x013a, B:156:0x014c, B:157:0x015c, B:160:0x017d, B:162:0x0189, B:163:0x01ab, B:165:0x01b7, B:166:0x01d9, B:168:0x01e5, B:170:0x01eb, B:171:0x020c, B:172:0x021c, B:174:0x0228, B:176:0x0236, B:178:0x0242, B:179:0x027e, B:180:0x0285, B:181:0x02a1, B:183:0x02ad, B:184:0x02d2, B:186:0x02de, B:188:0x02ea, B:189:0x02f5, B:190:0x02fd, B:191:0x0316, B:193:0x0322, B:214:0x03df, B:216:0x03f8, B:217:0x03f9, B:221:0x0405, B:122:0x001c, B:124:0x0020, B:126:0x0026, B:128:0x0034, B:129:0x003a, B:130:0x003e, B:200:0x0378, B:202:0x038c, B:204:0x0390, B:207:0x03b3, B:209:0x03b9), top: B:229:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A04(FbUserSession fbUserSession, C42039JuN c42039JuN, C39293IlR c39293IlR, String str, String str2) {
        C62112rg c62112rgA0A;
        String strA0C;
        GlyphView glyphView;
        int i;
        synchronized (c42039JuN) {
            c39293IlR.BiQ("maybe_show_dialtone_manual_switcher_start");
            C0M4 c0m4 = c42039JuN.A08;
            Activity activityA0C = AbstractC93754aD.A0C(c0m4);
            DialtoneManualSwitcher dialtoneManualSwitcherA0H = c42039JuN.A0H();
            if (dialtoneManualSwitcherA0H == null || activityA0C == null) {
                c39293IlR.BiQ("dialtone_manual_switcher_or_activity_null");
                A0C(c42039JuN, activityA0C == null ? "fup_interstitial_not_shown_no_activity" : "fup_interstitial_not_shown_no_banner", str, str2, null);
            } else {
                if (c42039JuN.A04 != null) {
                    if (A0F(c42039JuN) || AbstractC93734aB.A0t(c42039JuN.A0L).A05("autoflex_paid_mode_banner")) {
                        glyphView = c42039JuN.A04.A04;
                        i = 0;
                    } else {
                        glyphView = c42039JuN.A04.A04;
                        i = 8;
                    }
                    glyphView.setVisibility(i);
                }
                C0M4 c0m42 = c42039JuN.A06;
                if (AbstractC93734aB.A0t(((AnonymousClass539) c0m42.get()).A02).A05("banner_notifications")) {
                    dialtoneManualSwitcherA0H.A0L = false;
                    dialtoneManualSwitcherA0H.A06.setVisibility(8);
                    TG0 tg0A01 = ((AnonymousClass539) c42039JuN.A06.get()).A01();
                    if (tg0A01 != null) {
                        Map mapA04 = ((AnonymousClass539) c42039JuN.A06.get()).A04();
                        String str3 = tg0A01.A02;
                        if (!mapA04.containsKey(str3) || ((Long) mapA04.get(str3)).longValue() + (tg0A01.A00 * 1000) <= System.currentTimeMillis()) {
                            dialtoneManualSwitcherA0H.A0L = true;
                        }
                    }
                }
                if (!A0F(c42039JuN)) {
                    if (A0E(c42039JuN)) {
                        dialtoneManualSwitcherA0H.A0H("OpenMon", C01872._name_removed__res_0x7f18000c);
                        c42039JuN.A0T = "open_monetization_banner";
                        dialtoneManualSwitcherA0H.setVisibility(0);
                        c39293IlR.BiQ("on_open_monetization_banner");
                    } else {
                        C0M4 c0m43 = c42039JuN.A0L;
                        if (AbstractC93734aB.A0t(c0m43).A05("zero_state")) {
                            dialtoneManualSwitcherA0H.A02 = c42039JuN.A05;
                            dialtoneManualSwitcherA0H.A0H(AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), AbstractC93724aA.A00(1267), 2132024546), C01872._name_removed__res_0x7f180284);
                            dialtoneManualSwitcherA0H.setVisibility(0);
                            c42039JuN.A0T = "zero_state";
                            c39293IlR.BiQ("on_jumpstart_banner");
                        } else if (AnonymousClass539.A00((AnonymousClass539) c0m42.get())) {
                            c39293IlR.BiQ("on_zorp_banner");
                            String str4 = "zorp_paid_mode_banner";
                            if (AbstractC93734aB.A0t(c0m43).A05("zorp_paid_mode_banner")) {
                                dialtoneManualSwitcherA0H.A0F(fbUserSession, c39293IlR, AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), "flex_banner_data_mode_title_short", 2132022791));
                            } else {
                                dialtoneManualSwitcherA0H.A0F(fbUserSession, c39293IlR, AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), "zorp_banner_text", 2132035716));
                                str4 = "freemium_models_banner";
                                if (!AbstractC93734aB.A0t(c0m43).A05("freemium_models_banner")) {
                                    str4 = "freemium_models_fup_banner";
                                }
                            }
                            c42039JuN.A0T = str4;
                            dialtoneManualSwitcherA0H.A02 = c42039JuN.A05;
                            dialtoneManualSwitcherA0H.setVisibility(0);
                            c39293IlR.BiQ("on_zorp_banner_show");
                        } else if (AbstractC93734aB.A0t(c0m43).A05("freemium_models_banner")) {
                            dialtoneManualSwitcherA0H.A0G(AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), "freemium_banner_text", 2132022873));
                            dialtoneManualSwitcherA0H.A02 = c42039JuN.A05;
                            dialtoneManualSwitcherA0H.setVisibility(0);
                            c42039JuN.A0T = "freemium_models_banner";
                            c39293IlR.BiQ("on_zorp_deprecated_holdout_banner");
                        } else if (AbstractC93734aB.A0t(c0m43).A05("freemium_models_fup_banner")) {
                            dialtoneManualSwitcherA0H.A0G(AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), "freemium_banner_text_no_fup", 2132022874));
                            dialtoneManualSwitcherA0H.A02 = c42039JuN.A05;
                            dialtoneManualSwitcherA0H.setVisibility(0);
                            c42039JuN.A0T = "freemium_models_fup_banner";
                            c39293IlR.BiQ("on_zorp_fup_deprecated_holdout_banner");
                        } else if (AbstractC93734aB.A0t(c0m43).A05("autoflex_banner")) {
                            if (AbstractC36438HSt.A1Z(c0m4)) {
                                dialtoneManualSwitcherA0H.A0H(AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), "zboff_free_banner", 2132018918), C01872._name_removed__res_0x7f180284);
                                dialtoneManualSwitcherA0H.setVisibility(0);
                                c42039JuN.A0T = "autoflex_banner";
                                c39293IlR.BiQ("on_autoflex_banner_enabled");
                            } else {
                                A08(c42039JuN);
                                c39293IlR.BiQ("on_autoflex_banner_not_enabled");
                                A0C(c42039JuN, "fup_interstitial_not_shown_af_banner_not_enabled", str, str2, null);
                            }
                        } else if (AbstractC93734aB.A0t(c0m43).A05("autoflex_paid_mode_banner") && !((C41878Jqy) c42039JuN.A0A.get()).A01("autoflex_paid_mode_banner")) {
                            if (AbstractC93734aB.A0t(c0m43).A05("autoflex_paid_mode_banner_b4o")) {
                                C0M4 c0m44 = c42039JuN.A0J;
                                dialtoneManualSwitcherA0H.A0H(AbstractC36435HSq.A12(c0m44).A04(fbUserSession, "autoflex_paid_banner_with_carrier_name", activityA0C.getString(2132018927, C18N.A0b(c42039JuN.A0R).A0G(C1O2.NORMAL, AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c0m44), "dialtone_switcher_default_carrier", 2132021643)))), EnumC41571rt.A1f.lightModeFallBackColorRes);
                                dialtoneManualSwitcherA0H.setVisibility(0);
                                c42039JuN.A0T = "autoflex_paid_mode_banner_b4o";
                            } else {
                                dialtoneManualSwitcherA0H.A0H(AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), "autoflex_paid_banner", 2132018926), EnumC41571rt.A1f.lightModeFallBackColorRes);
                                dialtoneManualSwitcherA0H.setVisibility(0);
                                c42039JuN.A0T = "autoflex_paid_mode_banner";
                            }
                            c39293IlR.BiQ("on_autoflex_paid_banner");
                        } else if (AbstractC93734aB.A0t(c0m43).A05("special_pricing_free_photo_video_banner")) {
                            dialtoneManualSwitcherA0H.A02 = c42039JuN.A05;
                            dialtoneManualSwitcherA0H.A0H(AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), "special_pricing_with_video_banner_text", 2132033356), C01872._name_removed__res_0x7f18000c);
                            dialtoneManualSwitcherA0H.setVisibility(0);
                            c42039JuN.A0T = "special_pricing_free_photo_video_banner";
                            c39293IlR.BiQ("on_sp_video_banner");
                        } else if (AbstractC93734aB.A0t(c0m43).A05("special_pricing_free_photo_banner")) {
                            if (AbstractC93734aB.A0t(c0m43).A05("manual_switcher_mode")) {
                                A02(fbUserSession, c42039JuN);
                                dialtoneManualSwitcherA0H.setVisibility(0);
                                dialtoneManualSwitcherA0H.A0J.setVisibility(0);
                            } else {
                                dialtoneManualSwitcherA0H.A0H(AbstractC36440HSv.A0f(activityA0C, fbUserSession, AbstractC36435HSq.A12(c42039JuN.A0J), "special_pricing_no_video_banner_text", 2132033355), C01872._name_removed__res_0x7f18000c);
                                dialtoneManualSwitcherA0H.setVisibility(0);
                            }
                            c42039JuN.A0T = "special_pricing_free_photo_banner";
                            c39293IlR.BiQ("on_sp_photo_banner");
                        } else if (AbstractC93734aB.A0t(c0m43).A05("manual_switcher_mode")) {
                            A02(fbUserSession, c42039JuN);
                            c42039JuN.A0T = "manual_switcher_mode";
                            dialtoneManualSwitcherA0H.setVisibility(0);
                            dialtoneManualSwitcherA0H.A0J.setVisibility(0);
                            c39293IlR.BiQ("on_manual_switch_banner");
                        } else {
                            A08(c42039JuN);
                            A0B(c42039JuN, "unsupported_banner_features", str2, str, A01(c42039JuN));
                            c39293IlR.BiQ("on_unsupported_ui_feature");
                            A0C(c42039JuN, "fup_interstitial_not_shown_unsupported_banner_features", str, str2, null);
                        }
                    }
                    A07(dialtoneManualSwitcherA0H, c42039JuN, c42039JuN.A0T);
                    String str5 = c42039JuN.A0T;
                    if (AbstractC93734aB.A0t(((AnonymousClass539) c42039JuN.A06.get()).A02).A05("banner_notifications")) {
                        c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c42039JuN.A0E), "zero_banner_notification_impression");
                        C0M4 c0m45 = c42039JuN.A0R;
                        String strA04 = C36881iW.A04(c0m45);
                        strA0C = C18N.A0b(c0m45).A0C(AbstractC41861sQ.A00());
                        if (strA0C == null) {
                        }
                        if (c62112rgA0A.isSampled()) {
                        }
                    }
                    if (!A0G(c42039JuN, C1CO.A08())) {
                    }
                    c42039JuN.A0V = true;
                    A09(c42039JuN);
                    A03(fbUserSession, c42039JuN);
                    c39293IlR.BiQ("maybe_show_dialtone_manual_switcher_end");
                } else if (((C41878Jqy) c42039JuN.A0A.get()).A01("wifi_banner")) {
                    A08(c42039JuN);
                    c39293IlR.BiQ("banner_hidden_on_wifi_banner_snooze");
                    A0C(c42039JuN, "fup_interstitial_not_shown_banner_hidden_wifi", str, str2, null);
                } else {
                    C57256Sjo c57256SjoA03 = C50e.A03(AbstractC36435HSq.A13(c42039JuN.A0M));
                    String str6 = c57256SjoA03 != null ? c57256SjoA03.A01 : "";
                    dialtoneManualSwitcherA0H.A0E.setVisibility(0);
                    dialtoneManualSwitcherA0H.A0J.setVisibility(8);
                    FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(dialtoneManualSwitcherA0H);
                    int i2 = EnumC41571rt.A0G.lightModeFallBackColorRes;
                    EnumC41571rt enumC41571rt = EnumC41571rt.A09;
                    DialtoneManualSwitcher.A0C(dialtoneManualSwitcherA0H, enumC41571rt, EnumC41571rt.A0H, str6, i2);
                    DialtoneManualSwitcher.A03(Typeface.DEFAULT, fbUserSessionA0I, dialtoneManualSwitcherA0H, enumC41571rt);
                    c42039JuN.A0T = "wifi_banner";
                    dialtoneManualSwitcherA0H.setVisibility(0);
                    c39293IlR.BiQ("on_wifi_banner_enabled");
                    A07(dialtoneManualSwitcherA0H, c42039JuN, c42039JuN.A0T);
                    String str52 = c42039JuN.A0T;
                    if (AbstractC93734aB.A0t(((AnonymousClass539) c42039JuN.A06.get()).A02).A05("banner_notifications") && dialtoneManualSwitcherA0H.A0L) {
                        c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c42039JuN.A0E), "zero_banner_notification_impression");
                        C0M4 c0m452 = c42039JuN.A0R;
                        String strA042 = C36881iW.A04(c0m452);
                        strA0C = C18N.A0b(c0m452).A0C(AbstractC41861sQ.A00());
                        if (strA0C == null) {
                            strA0C = "";
                        }
                        if (c62112rgA0A.isSampled()) {
                            AbstractC36439HSu.A1K(c62112rgA0A, str52, strA042, strA0C);
                            c62112rgA0A.A7f("banner_text", "");
                            c62112rgA0A.Beo();
                        }
                    }
                    if (!A0G(c42039JuN, C1CO.A08())) {
                        A06(fbUserSession, c42039JuN, str, str2);
                    }
                    c42039JuN.A0V = true;
                    A09(c42039JuN);
                    A03(fbUserSession, c42039JuN);
                    c39293IlR.BiQ("maybe_show_dialtone_manual_switcher_end");
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r11v0 X.JuN) */
    public static synchronized void A05(FbUserSession fbUserSession, C42039JuN c42039JuN, C39293IlR c39293IlR, String str, String str2) {
        synchronized (c42039JuN) {
            Boolean bool = (Boolean) AbstractC272018e.A05(16675);
            boolean zBooleanValue = bool.booleanValue();
            boolean zA0F = A0F(c42039JuN);
            boolean zA0E = A0E(c42039JuN);
            if (zBooleanValue || zA0F || zA0E) {
                c39293IlR.BiQ("refresh_banner_visibility");
                A04(fbUserSession, c42039JuN, c39293IlR, str, str2);
            } else {
                A08(c42039JuN);
                c39293IlR.BiQ("on_hide_banner");
                A0B(c42039JuN, "hide_banner", str2, str, A01(c42039JuN));
                A0C(c42039JuN, "fup_interstitial_not_shown_hide_banner", str, str2, C5YT.A00(new Map.Entry[]{new AbstractMap.SimpleEntry("is_zero_rating_campaign_enabled", bool), new AbstractMap.SimpleEntry("is_wifi_banner_enabled", Boolean.valueOf(zA0F)), new AbstractMap.SimpleEntry("is_open_monetization_banner_enabled", Boolean.valueOf(zA0E)), new AbstractMap.SimpleEntry("is_currently_updating", C18N.A0g())}));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(FbUserSession fbUserSession, C42039JuN c42039JuN, String str, String str2) {
        boolean z;
        String str3;
        String str4;
        C48c c48cA0V;
        C28051Cd c28051CdA0T;
        long timeInMillis;
        Activity activityA0C;
        JXH jxh = (JXH) c42039JuN.A09.get();
        String strA01 = A01(c42039JuN);
        C0M4 c0m4 = c42039JuN.A0N;
        DialogC39079Ifq dialogC39079Ifq = ((C42024Ju1) c0m4.get()).A04;
        if (dialogC39079Ifq != null) {
            z = dialogC39079Ifq.isShowing();
        }
        C39295IlT c39295IlTA00 = jxh.A00(str, strA01, str2, z);
        if (c39295IlTA00 == null) {
            A0B(c42039JuN, "no_fup_feature", str2, str, strA01);
            return;
        }
        if (!AbstractC93734aB.A0t(jxh.A05).A07(JXH.A09)) {
            str3 = "fup_interstitial_should_not_show";
        } else if (strA01 != null) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
            String strBGD = mobileConfigUnsafeContext.BGD(72905609560981982L);
            if (!AbstractC29281Ij.A0A(strBGD) && AnonymousClass001.A0y(strBGD.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)).contains(strA01) && mobileConfigUnsafeContext.Ac4(72342659607700477L)) {
                str4 = "fup_interstitial_not_shown_denylist";
            } else {
                C0M4 c0m42 = jxh.A05;
                str4 = "fup_interstitial_not_shown_cooldown";
                if (AbstractC93734aB.A0t(c0m42).A06("zero_fup_interstitial")) {
                    jxh.A04.get();
                    if (System.currentTimeMillis() - C18O.A06(C18N.A0Q(jxh.A02), C18N.A0T(((C28991He) jxh.A07.get()).A0j)) >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                        c48cA0V = C18P.A0V(jxh.A02);
                        c28051CdA0T = C18N.A0T(((C28991He) jxh.A07.get()).A0j);
                        jxh.A04.get();
                        timeInMillis = System.currentTimeMillis();
                        c48cA0V.CkB(c28051CdA0T, timeInMillis);
                        c48cA0V.commit();
                        activityA0C = AbstractC93754aD.A0C(c42039JuN.A08);
                        if (activityA0C == null) {
                            c39295IlTA00.BiQ("fup_interstitial_should_show");
                            C42024Ju1 c42024Ju1 = (C42024Ju1) c0m4.get();
                            K9S k9s = new K9S(fbUserSession, jxh);
                            jxh.A08 = k9s;
                            c42024Ju1.A08(activityA0C, k9s, c39295IlTA00, null, "zero_fup_interstitial");
                            return;
                        }
                        str3 = "fup_interstitial_not_shown_no_activity";
                    }
                } else {
                    if (AbstractC93734aB.A0t(c0m42).A05("freemium_fup_interstitial")) {
                        jxh.A04.get();
                        if (System.currentTimeMillis() >= C18O.A06(C18N.A0Q(jxh.A02), C18N.A0T(((C28991He) jxh.A07.get()).A0N))) {
                            c48cA0V = C18P.A0V(jxh.A02);
                            c28051CdA0T = C18N.A0T(((C28991He) jxh.A07.get()).A0N);
                            Calendar calendar = Calendar.getInstance();
                            jxh.A04.get();
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(11, 0);
                            AbstractC22362AkN.A1W(calendar);
                            timeInMillis = calendar.getTimeInMillis() + 86400000;
                            c48cA0V.CkB(c28051CdA0T, timeInMillis);
                            c48cA0V.commit();
                        }
                    }
                    activityA0C = AbstractC93754aD.A0C(c42039JuN.A08);
                    if (activityA0C == null) {
                    }
                }
            }
            c39295IlTA00.ARE(str4);
            str3 = "fup_interstitial_should_not_show";
        }
        c39295IlTA00.ARE(str3);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.JuN) */
    public static synchronized void A07(DialtoneManualSwitcher dialtoneManualSwitcher, C42039JuN c42039JuN, String str) {
        synchronized (c42039JuN) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c42039JuN.A0E), "zero_banner_impression");
            C0M4 c0m4 = c42039JuN.A0R;
            String strA04 = C36881iW.A04(c0m4);
            if (A0F(c42039JuN)) {
                strA04 = Integer.toString(AbstractC36438HSt.A0L(c42039JuN.A0M));
            }
            String strA0C = C18N.A0b(c0m4).A0C(AbstractC41861sQ.A00());
            if (strA0C == null) {
                strA0C = "";
            }
            if (c62112rgA0A.isSampled()) {
                AbstractC36439HSu.A1K(c62112rgA0A, str, strA04, strA0C);
                CharSequence text = dialtoneManualSwitcher.A0I.getText();
                c62112rgA0A.A7f("banner_text", text == null ? "" : text.toString());
                c62112rgA0A.Beo();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.JuN) */
    public static synchronized void A08(C42039JuN c42039JuN) {
        synchronized (c42039JuN) {
            DialtoneManualSwitcher dialtoneManualSwitcher = c42039JuN.A04;
            if (dialtoneManualSwitcher != null) {
                dialtoneManualSwitcher.setVisibility(8);
                c42039JuN.A0V = false;
                A09(c42039JuN);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.JuN) */
    public static synchronized void A09(C42039JuN c42039JuN) {
        synchronized (c42039JuN) {
            try {
                if (c42039JuN.A0V) {
                    AbstractC272018e.A05(115194);
                    DialtoneManualSwitcher dialtoneManualSwitcher = c42039JuN.A04;
                    if (dialtoneManualSwitcher != null) {
                        dialtoneManualSwitcher.getHeight();
                        c42039JuN.A04.getPaddingTop();
                    }
                }
                Iterator it = c42039JuN.A0U.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onChanged");
                }
            } catch (Throwable th) {
            }
        }
    }

    public static void A0A(C42039JuN c42039JuN, C39293IlR c39293IlR, String str) {
        DialtoneManualSwitcher dialtoneManualSwitcherA0H = c42039JuN.A0H();
        boolean z = false;
        if (dialtoneManualSwitcherA0H != null && dialtoneManualSwitcherA0H.getVisibility() == 0) {
            z = true;
        }
        c39293IlR.A03("is_banner_visible", z);
        c39293IlR.ARE(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0B(C42039JuN c42039JuN, String str, String str2, String str3, String str4) {
        DialogC39079Ifq dialogC39079Ifq;
        boolean z;
        boolean z2;
        boolean z3;
        C0M4 c0m4 = c42039JuN.A0N;
        if ("zero_fup_interstitial".equals(((C42024Ju1) c0m4.get()).A07) && (dialogC39079Ifq = ((C42024Ju1) c0m4.get()).A04) != null && dialogC39079Ifq.isShowing()) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (str.equals("hide_banner")) {
                z = C18N.A1X(interfaceC90164IoA08, 36310632788395038L);
            }
            if (str.equals("no_fup_feature")) {
                z2 = C18N.A1X(interfaceC90164IoA08, 36310632788460575L);
            }
            boolean z4 = str.equals("unsupported_banner_features") && C18N.A1X(interfaceC90164IoA08, 36310632788526112L);
            if (z || z2 || z4) {
                ((C42024Ju1) c0m4.get()).A06();
                C36881iW c36881iW = (C36881iW) c42039JuN.A0R.get();
                DialogC39079Ifq dialogC39079Ifq2 = ((C42024Ju1) c0m4.get()).A04;
                if (dialogC39079Ifq2 != null) {
                    z3 = dialogC39079Ifq2.isShowing();
                }
                C24750yX.A0G(c36881iW, 2);
                C39295IlT c39295IlT = new C39295IlT(str2, true, true);
                c39295IlT.A01();
                c39295IlT.A02(c36881iW, str3);
                c39295IlT.A5J("interstitial_type", "");
                c39295IlT.A03("is_interstitial_shown", z3);
                c39295IlT.A5J("zr_status", c36881iW.A0I(C36881iW.A02(), ""));
                if (str4 != null) {
                    c39295IlT.A5J("location", str4);
                }
                c39295IlT.A5J(AbstractC22351AkC.A00(519), str);
                c39295IlT.ARE("fup_interstitial_auto_dismissed");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0C(C42039JuN c42039JuN, String str, String str2, String str3, Map map) {
        boolean z;
        C0M4 c0m4 = c42039JuN.A09;
        if (c0m4 != null) {
            JXH jxh = (JXH) c0m4.get();
            String strA01 = A01(c42039JuN);
            DialogC39079Ifq dialogC39079Ifq = ((C42024Ju1) c42039JuN.A0N.get()).A04;
            if (dialogC39079Ifq != null) {
                z = dialogC39079Ifq.isShowing();
            }
            C39295IlT c39295IlTA00 = jxh.A00(str2, strA01, str3, z);
            if (c39295IlTA00 != null) {
                if (map != null) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        c39295IlTA00.A03(AnonymousClass001.A0j(entryA13), AnonymousClass001.A1U(entryA13.getValue()));
                    }
                }
                c39295IlTA00.ARE(str);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.JuN) */
    public static synchronized void A0D(C42039JuN c42039JuN, boolean z) {
        synchronized (c42039JuN) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c42039JuN.A0E), "zero_toggle_click");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("carrier_id", AbstractC93734aB.A0S(c42039JuN.A08).A0E());
                c62112rgA0A.A5N("is_in_free_mode", Boolean.valueOf(z));
                c62112rgA0A.Beo();
            }
        }
    }

    public static boolean A0E(C42039JuN c42039JuN) {
        if (AbstractC93734aB.A0t(c42039JuN.A0L).A05("external_zbd")) {
            return !C18N.A0Q(c42039JuN.A0C).BGI(C18N.A0T(C18O.A0N().A0J), XplatRemoteAsset.UNKNOWN).equals("full_balance");
        }
        return false;
    }

    public static boolean A0F(C42039JuN c42039JuN) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return AbstractC36435HSq.A13(c42039JuN.A0M).A0I() && AbstractC36438HSt.A0v(c42039JuN.A0O).equals("wifi") && !(mobileConfigUnsafeContext.Ac4(36310632785576958L) ? mobileConfigUnsafeContext.Ac4(36314240545530032L) : C18N.A0Q(c42039JuN.A0C).Ac7(C18N.A0T(C18O.A0N().A02), false));
    }

    public static boolean A0G(C42039JuN c42039JuN, InterfaceC90164Io interfaceC90164Io) {
        C40691qE c40691qEA0t = AbstractC93734aB.A0t(((JXH) c42039JuN.A09.get()).A05);
        Set set = JXH.A09;
        if (c40691qEA0t.A07(set) && C18N.A1X(interfaceC90164Io, 36310632788591649L)) {
            return true;
        }
        return AbstractC93734aB.A0t(((JXH) c42039JuN.A09.get()).A05).A07(set) && C18N.A1X(interfaceC90164Io, 36310632788853795L);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0099 A[Catch: all -> 0x0154, TryCatch #0 {, blocks: (B:76:0x0002, B:78:0x0006, B:90:0x0030, B:92:0x0038, B:94:0x003c, B:95:0x0050, B:97:0x0054, B:99:0x0072, B:101:0x007e, B:103:0x008d, B:105:0x0093, B:107:0x0099, B:121:0x00e9, B:123:0x00f6, B:125:0x0112, B:127:0x0124, B:129:0x0136, B:131:0x013c, B:108:0x009e, B:110:0x00b7, B:112:0x00c3, B:114:0x00cf, B:116:0x00d5, B:119:0x00e1, B:118:0x00db, B:89:0x002f, B:120:0x00e6, B:81:0x000e, B:83:0x0021, B:85:0x0027), top: B:141:0x0002, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0124 A[Catch: all -> 0x0154, TryCatch #0 {, blocks: (B:76:0x0002, B:78:0x0006, B:90:0x0030, B:92:0x0038, B:94:0x003c, B:95:0x0050, B:97:0x0054, B:99:0x0072, B:101:0x007e, B:103:0x008d, B:105:0x0093, B:107:0x0099, B:121:0x00e9, B:123:0x00f6, B:125:0x0112, B:127:0x0124, B:129:0x0136, B:131:0x013c, B:108:0x009e, B:110:0x00b7, B:112:0x00c3, B:114:0x00cf, B:116:0x00d5, B:119:0x00e1, B:118:0x00db, B:89:0x002f, B:120:0x00e6, B:81:0x000e, B:83:0x0021, B:85:0x0027), top: B:141:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized DialtoneManualSwitcher A0H() {
        if (this.A04 == null) {
            if (this.A01 != null) {
                AbstractC93744aC.A17(this.A00);
                if (!AbstractC93734aB.A0t(this.A0L).A07(A0X) && !A0F(this)) {
                    if (A0E(this)) {
                    }
                }
                if (this.A01.getParent() != null) {
                    ViewStub viewStub = this.A01;
                    if (viewStub != null) {
                        this.A04 = (DialtoneManualSwitcher) viewStub.inflate();
                        AbstractC272018e.A05(115194);
                        K0K.A00(this.A04, this, 2);
                    }
                    if (this.A04 != null) {
                        C41894JrF c41894JrF = (C41894JrF) AbstractC272018e.A05(115194);
                        AbstractC272018e.A05(115194);
                        C1BN.A0A();
                        if (!C18N.A1X(C1CO.A08(), 36310632783873004L)) {
                            Context context = this.A00;
                            C24750yX.A0G(context, 0);
                            if (!C41894JrF.A01(c41894JrF) || !C18N.A1X(C41894JrF.A00(c41894JrF), 72339240821588462L) || !c41894JrF.A03(context) || !C41894JrF.A01(c41894JrF)) {
                                C1BN.A0A();
                                if (!C18N.A1X(C1CO.A08(), 36310632783873004L)) {
                                    C0K4 c0k4 = ((C27178Cq9) C273418w.A0D(c41894JrF.A00)).A01;
                                    c0k4.getValue();
                                    if (!C18N.A1X(C1CO.A03(), 72340516421703027L)) {
                                        c0k4.getValue();
                                        if (!C18N.A1X(C1CO.A03(), 72340159936401739L)) {
                                            C1BN.A0A();
                                            if (C18N.A1X(C1CO.A08(), 36312123127435710L) && C41894JrF.A01(c41894JrF)) {
                                                C1BN.A0A();
                                                if (!C18N.A1X(C1CO.A08(), 36310632783873004L)) {
                                                }
                                            } else {
                                                this.A04.setPadding(0, 0, 0, 0);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(this.A00, 65552));
                        C0M4 c0m4 = this.A0L;
                        if (AbstractC93734aB.A0t(c0m4).A05("manual_switcher_mode") || AbstractC93734aB.A0t(c0m4).A05("autoflex_banner") || AbstractC93734aB.A0t(c0m4).A05("autoflex_paid_mode_banner") || A0F(this) || A0E(this)) {
                            this.A04.A02 = this.A05;
                        }
                        A08(this);
                        this.A01 = null;
                    }
                }
            }
            return null;
        }
        return this.A04;
    }

    public void A0I(FbUserSession fbUserSession) {
        if (A0G(this, C1CO.A08())) {
            A06(fbUserSession, this, "on_screen_load", null);
        }
        this.A02.Cm1();
        C39293IlR c39293IlRA00 = A00(this, "on_screen_load", null);
        A05(fbUserSession, this, c39293IlRA00, "on_screen_load", null);
        A0A(this, c39293IlRA00, "end_on_resume_called");
    }
}
