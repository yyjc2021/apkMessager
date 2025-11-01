package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.SwitchPreference;
import android.preference.TwoStatePreference;
import com.facebook.abtest.gkprefs.GkSettingsListActivityLike;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.debug.saddataoverlay.SadDataOverlaySettingsActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.messenger.common.contactselector.PaymentContactSelectorActivity;
import com.facebook.payments.p2p.messenger.common.contactselector.PaymentContactSelectorConfiguration;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentMethodsMessengerPayPreferences;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.debug.QuickPromotionFiltersActivity;
import com.facebook.quickpromotion.debug.QuickPromotionSettingsActivity;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.zero.internal.ZeroDogfoodingAppActivity;
import com.facebook.zero.internal.ZeroInternStatusActivity;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nah */
/* loaded from: classes9.dex */
public final class C48772Nah implements Preference.OnPreferenceClickListener {

    /* renamed from: $t */
    public final int f2818$t;
    public final Object A00;

    public C48772Nah(Object obj, int i) {
        this.f2818$t = i;
        this.A00 = obj;
    }

    public static void A00(Preference preference, int i) {
        preference.setOnPreferenceClickListener(new C48772Nah(preference, i));
    }

    public static void A01(Preference preference, Object obj, int i) {
        preference.setOnPreferenceClickListener(new C48772Nah(obj, i));
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) throws Resources.NotFoundException {
        Intent intentAu1;
        C070909i c070909iA0o;
        Context context;
        String str;
        Context context2;
        Intent intentA00;
        C070909i c070909iA0M;
        switch (this.f2818$t) {
            case 0:
                GkSettingsListActivityLike gkSettingsListActivityLike = (GkSettingsListActivityLike) this.A00;
                C28051Cd c28051Cd = GkSettingsListActivityLike.A09;
                C1A9 c1a9 = (C1A9) gkSettingsListActivityLike.A02;
                int iB2l = c1a9.A06.B2l();
                TriState[] triStateArr = new TriState[iB2l];
                TriState[] triStateArr2 = new TriState[iB2l];
                TriState triState = TriState.UNSET;
                Arrays.fill(triStateArr2, triState);
                C1A9.A02(c1a9, triStateArr, triStateArr2, true);
                C1A9 c1a92 = (C1A9) gkSettingsListActivityLike.A03;
                int iB2l2 = c1a92.A06.B2l();
                TriState[] triStateArr3 = new TriState[iB2l2];
                TriState[] triStateArr4 = new TriState[iB2l2];
                Arrays.fill(triStateArr4, triState);
                C1A9.A02(c1a92, triStateArr3, triStateArr4, true);
                GkSettingsListActivityLike.A01(gkSettingsListActivityLike);
                return true;
            case 1:
                SadDataOverlaySettingsActivity sadDataOverlaySettingsActivity = (SadDataOverlaySettingsActivity) this.A00;
                C0M4 c0m4 = sadDataOverlaySettingsActivity.A03;
                if (c0m4 == null) {
                    str = "sadDataOverlayUtils";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C1KD c1kd = (C1KD) c0m4.get();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                Iterator it = c1kd.A01.iterator();
                while (it.hasNext()) {
                    for (C61662qv c61662qv : ((C1KE) it.next()).A00()) {
                        sbA0k.append(c61662qv.A02);
                        sbA0k.append(": ");
                        sbA0k.append(C18N.A05(C273418w.A0B(c1kd.A00), AbstractC48601NBr.A00(c61662qv)));
                        sbA0k.append("; ");
                    }
                }
                ClipData clipDataNewPlainText = ClipData.newPlainText("", C24750yX.A03(sbA0k));
                Object systemService = sadDataOverlaySettingsActivity.getSystemService("clipboard");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
                return true;
            case 2:
                LIh lIh = (LIh) this.A00;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("ref", "dialtone_internal_settings");
                HQV hqv = (HQV) lIh.A01.get();
                Context context3 = lIh.getContext();
                String strA00 = AbstractC36434HSp.A00(42);
                intentAu1 = hqv.Au1(context3, strA00);
                if (intentAu1 == null) {
                    intentAu1 = AbstractC76803hP.A03();
                    AbstractC44814L6t.A11(intentAu1, strA00);
                }
                intentAu1.putExtras(bundleA0G);
                c070909iA0o = AbstractC44812L6r.A0o(lIh.A00);
                context = lIh.A02;
                c070909iA0o.A0B(context, intentAu1);
                return true;
            case 3:
                LIi lIi = (LIi) this.A00;
                intentAu1 = ((HQV) lIi.A01.get()).Au1(lIi.getContext(), C18M.A00(86));
                if (intentAu1 != null) {
                    intentAu1.putExtra("ref", "debug_switch_to_paid");
                    c070909iA0o = AbstractC44812L6r.A0o(lIi.A00);
                    context = lIi.A02;
                    c070909iA0o.A0B(context, intentAu1);
                }
                return true;
            case 4:
                M2W m2w = (M2W) this.A00;
                m2w.A01.A00(preference);
                context2 = m2w.getContext();
                if (context2 != null) {
                    C38941mF c38941mF = C38941mF.A00;
                    C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w.A0r("product_type", "FBPAY_HUB".toLowerCase(Locale.US));
                    c2l6A0w.A0r("session_id", m2w.A02);
                    C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w2.A0r("fbpay_params", c2l6A0w.toString());
                    intentA00 = AbstractC47193Me1.A00(context2, "fb_pay_hub", "fb_pay", c2l6A0w2.toString());
                    c070909iA0M = C18O.A0M();
                    c070909iA0M.A0B(context2, intentA00);
                }
                return true;
            case 5:
                M2V m2v = (M2V) this.A00;
                C6UO c6uo = m2v.A05;
                FbUserSession fbUserSession = m2v.A00;
                AnonymousClass066.A00(fbUserSession);
                c6uo.A04(fbUserSession, LBI.SEND_OR_REQUEST, LBJ.A01, EnumC46673MKz.SETTINGS.mValue);
                if (C18N.A1X(AbstractC44812L6r.A0e(((C182898j8) m2v.A03.get()).A00), 36312651414115722L)) {
                    AnonymousClass066.A00(m2v.A00);
                    Context contextRequireContext = m2v.requireContext();
                    String str2 = LBG.A0E.type;
                    C7BY c7by = c6uo.A00;
                    AnonymousClass066.A00(c7by);
                    String str3 = c7by.A04;
                    AnonymousClass066.A00(str3);
                    C18Q.A0W(contextRequireContext, str2, str3);
                    N3I n3i = new N3I("com.bloks.www.p2p.payment.friendpicker");
                    n3i.A02("entry_point", str2);
                    n3i.A02("session_id", str3);
                    C44827L7j.A08(contextRequireContext, n3i);
                    return true;
                }
                m2v.A01.A00(preference);
                C35291fi c35291fiA09 = AbstractC44810L6p.A09(m2v.A04);
                if (LNW.A00 == null) {
                    synchronized (LNW.class) {
                        if (LNW.A00 == null) {
                            LNW.A00 = new LNW(c35291fiA09);
                        }
                    }
                }
                C45075LNs.A06(LNW.A00, "p2p_settings_p2p_payments_click", "p2p_settings");
                P2pPaymentData p2pPaymentData = new P2pPaymentData(null, null, null, null, null, null, ImmutableList.m410of(), null, null, null, null, null, null, null, null, AnonymousClass001.A0x());
                HashSet hashSetA0x = AnonymousClass001.A0x();
                LBG lbg = LBG.A0P;
                P2pPaymentConfig p2pPaymentConfig = new P2pPaymentConfig(null, null, null, null, null, null, MGg.A06, lbg, null, null, null, null, null, null, true, "USD", null, lbg.type, "", null, null, null, null, "", hashSetA0x, false, false);
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable("p2p_payment_data", p2pPaymentData);
                bundleA0G2.putParcelable("p2p_payment_config", p2pPaymentConfig);
                String string = m2v.getContext().getResources().getString(2132029945);
                C2N6.A07(string, "activityTitle");
                PaymentContactSelectorConfiguration paymentContactSelectorConfiguration = new PaymentContactSelectorConfiguration();
                C2N6.A07(string, "activityTitle");
                paymentContactSelectorConfiguration.A00 = string;
                paymentContactSelectorConfiguration.A01 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Intent intentA0E = C18N.A0E(m2v.getContext(), PaymentContactSelectorActivity.class);
                intentA0E.putExtra(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, "p2p_payments");
                intentA0E.putExtra(ECE.A00(148), paymentContactSelectorConfiguration);
                intentA0E.putExtra("extras_bundle", bundleA0G2);
                AbstractC44810L6p.A15(intentA0E, m2v);
                return true;
            case 6:
                PaymentMethodsMessengerPayPreferences paymentMethodsMessengerPayPreferences = (PaymentMethodsMessengerPayPreferences) this.A00;
                paymentMethodsMessengerPayPreferences.A06.A00(preference);
                ImmutableList immutableList = paymentMethodsMessengerPayPreferences.A09;
                C49733Nvr c49733Nvr = new C49733Nvr(paymentMethodsMessengerPayPreferences, 0);
                ImmutableList.m410of();
                C48184MvV c48184MvV = new C48184MvV(null, null, LBG.A0P, null, MH2.VERIFY, immutableList, null, false);
                C48388N2b c48388N2b = paymentMethodsMessengerPayPreferences.A07;
                FbUserSession fbUserSession2 = paymentMethodsMessengerPayPreferences.A01;
                AnonymousClass066.A00(fbUserSession2);
                c48388N2b.A02(fbUserSession2, c49733Nvr, c48184MvV);
                return true;
            case 7:
                ((M2S) this.A00).A00.A00(preference);
                return true;
            case 8:
                if (!(preference instanceof SwitchPreference)) {
                    return false;
                }
                TwoStatePreference twoStatePreference = (TwoStatePreference) preference;
                if (!twoStatePreference.isChecked()) {
                    twoStatePreference.setChecked(true);
                    return true;
                }
                String string2 = preference.getExtras().getString("product");
                C45419Ldc c45419Ldc = new C45419Ldc();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, string2, "product_override"), ((C84783ws) c45419Ldc).A00, "input");
                C99824lL c99824lL = new C99824lL(c45419Ldc);
                C46452M2b c46452M2b = (C46452M2b) this.A00;
                ImmutableMap immutableMap = C46452M2b.A06;
                FbUserSession fbUserSession3 = c46452M2b.A01;
                AnonymousClass066.A00(fbUserSession3);
                c46452M2b.requireContext();
                C1E6.A0C(c46452M2b.A04, LFk.A00(this, 37), C1O9.A02(fbUserSession3).A04(c99824lL));
                for (int i = 0; i < c46452M2b.A00.getPreferenceCount(); i++) {
                    TwoStatePreference twoStatePreference2 = (TwoStatePreference) c46452M2b.A00.getPreference(i);
                    if (twoStatePreference2 != preference) {
                        twoStatePreference2.setChecked(false);
                    }
                }
                return true;
            case 9:
                M2Z m2z = (M2Z) this.A00;
                m2z.A04.A00(preference);
                AbstractC44810L6p.A15(m2z.A05.A00(m2z.A07 == MFS.INCOMING ? EnumC46559MFm.INCOMING_PAYMENT_REQUESTS : EnumC46559MFm.OUTGOING_PAYMENT_REQUESTS), m2z);
                return true;
            case 10:
                M2T m2t = (M2T) this.A00;
                C0M4 c0m42 = m2t.A02;
                C6UO c6uo2 = (C6UO) c0m42.get();
                AnonymousClass066.A00(m2t.A00);
                MZp mZpA04 = C45074LNr.A04("action_click");
                mZpA04.A01(MLA.A0c);
                c6uo2.A06(mZpA04);
                m2t.A03.get();
                String strA0j = AbstractC93744aC.A0j();
                if (AbstractC44814L6t.A0a(c0m42) != null && AbstractC44814L6t.A0a(c0m42).A04 != null) {
                    strA0j = AbstractC44814L6t.A0a(c0m42).A04;
                }
                Context contextRequireContext2 = m2t.requireContext();
                String str4 = LBH.A0U.mValue;
                C18P.A1I(str4, strA0j);
                N3I n3i2 = new N3I("com.bloks.www.p2p.payment.split_payments.messenger_fb_pay_hub_entrypoint_controller");
                n3i2.A02("entry_point", str4);
                n3i2.A02("session_id", strA0j);
                C44827L7j.A08(contextRequireContext2, n3i2);
                return true;
            case 11:
                M2Y m2y = (M2Y) this.A00;
                m2y.A04.A00(preference);
                AbstractC44810L6p.A15(m2y.A05.A00(EnumC46559MFm.PAYMENT_TRANSACTIONS), m2y);
                return true;
            case 12:
                QuickPromotionFiltersActivity quickPromotionFiltersActivity = (QuickPromotionFiltersActivity) this.A00;
                if (quickPromotionFiltersActivity.A00 != null) {
                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(quickPromotionFiltersActivity.A01);
                    C28051Cd c28051Cd2 = AbstractC121185nL.A00;
                    C24750yX.A0G(fbSharedPreferencesA0B, 1);
                    C48c c48cEdit = fbSharedPreferencesA0B.edit();
                    c48cEdit.Cph(AbstractC121185nL.A02);
                    c48cEdit.commit();
                    AbstractC165607oQ.A1G(quickPromotionFiltersActivity, "Filters Reset", 1);
                    QuickPromotionFiltersActivity.A05(quickPromotionFiltersActivity);
                    return true;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                QuickPromotionSettingsActivity quickPromotionSettingsActivity = (QuickPromotionSettingsActivity) this.A00;
                NOi nOi = quickPromotionSettingsActivity.A07;
                NOi.A03(nOi, "QuickPromotionSettingsActivity", nOi.A00);
                Map map = quickPromotionSettingsActivity.A01;
                str = "quickPromotionNuxIds";
                if (map != null) {
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf(map.values());
                    C24750yX.A0F(immutableListCopyOf);
                    NOi.A01(nOi, immutableListCopyOf, "QuickPromotionSettingsActivity", nOi.A00);
                    MZ4 mz4 = (MZ4) C273418w.A0D(quickPromotionSettingsActivity.A06);
                    FbUserSession fbUserSession4 = quickPromotionSettingsActivity.A00;
                    if (fbUserSession4 != null) {
                        Map map2 = quickPromotionSettingsActivity.A01;
                        if (map2 != null) {
                            C1ER c1erA00 = mz4.A00(fbUserSession4, CallerContext.A07(quickPromotionSettingsActivity.getClass()), map2.values());
                            c1erA00.A05(new C34820Gfu(quickPromotionSettingsActivity, "Fetching Promotions..."));
                            C1EZ c1ezA00 = C1ER.A00(c1erA00, true);
                            LFk lFkA00 = LFk.A00(quickPromotionSettingsActivity, 41);
                            Executor executor = quickPromotionSettingsActivity.A02;
                            if (executor != null) {
                                C1E6.A0E(lFkA00, c1ezA00, executor);
                                return true;
                            }
                            str = "uiThreadExecutor";
                        }
                    } else {
                        str = "fbUserSession";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 14:
                ((FbVpsController) C273418w.A0D(((C44994LIl) this.A00).A00)).A0A();
                return true;
            case 15:
                LIT lit = (LIT) this.A00;
                context2 = lit.A00;
                intentA00 = C18N.A0E(context2, ZeroDogfoodingAppActivity.class);
                c070909iA0M = lit.A01.A06();
                c070909iA0M.A0B(context2, intentA00);
                return true;
            case 16:
                C44990LIb c44990LIb = (C44990LIb) this.A00;
                c44990LIb.A00.Cus(C18M.A00(1167));
                C30471Nz c30471NzA06 = ((C61612qq) C273418w.A0D(((C47860MpV) c44990LIb.A01.get()).A00)).A06(null);
                C48c c48cA0A = C273418w.A0A(c30471NzA06.A00);
                c48cA0A.Cph(c30471NzA06.A01);
                c48cA0A.commitImmediately();
                return true;
            case 17:
                AbstractC36435HSq.A13(((LIV) this.A00).A00).A0E("debug");
                return true;
            case 18:
                LIg lIg = (LIg) this.A00;
                C18N.A1I(lIg.A01.edit(), C18N.A0T(((AnonymousClass498) AbstractC272018e.A09(lIg.A00, 69207)).A06), false);
                LIg.A00(lIg);
                return true;
            default:
                LIj lIj = (LIj) this.A00;
                ((C10E) AbstractC36435HSq.A10(lIj.A01).A00.get()).A0B(lIj.getContext(), C18N.A0E(lIj.getContext(), ZeroInternStatusActivity.class));
                return true;
        }
    }
}
