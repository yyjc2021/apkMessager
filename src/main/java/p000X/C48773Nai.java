package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentMethodsMessengerPayPreferences;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.simplescreen.PaymentsSimpleScreenActivity;
import com.facebook.payments.simplescreen.model.EditPayPalScreenExtraData;
import com.facebook.payments.simplescreen.model.PaymentsSimpleScreenParams;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.debug.QuickPromotionSettingsActivity;
import com.facebook.quickpromotion.debug.QuickPromotionTriggersActivity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.zero.internal.ZeroE2ETestActivity;
import com.facebook.zero.internal.ZeroGatekeepersDebugActivity;
import com.facebook.zero.internal.ZeroUrlDebugActivity;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentDefaultInfo;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nai */
/* loaded from: classes9.dex */
public final class C48773Nai implements Preference.OnPreferenceClickListener {

    /* renamed from: $t */
    public final int f2819$t;
    public final Object A00;
    public final Object A01;

    public C48773Nai(FbUserSession fbUserSession, QuickPromotionSettingsActivity quickPromotionSettingsActivity, int i) {
        this.f2819$t = i;
        if (10 - i != 0) {
            this.A01 = quickPromotionSettingsActivity;
            this.A00 = fbUserSession;
        } else {
            this.A00 = fbUserSession;
            this.A01 = quickPromotionSettingsActivity;
        }
    }

    public static void A00(Preference preference, Object obj, int i) {
        preference.setOnPreferenceClickListener(new C48773Nai(obj, preference, i));
    }

    public static void A01(Preference preference, Object obj, Object obj2, int i) {
        preference.setOnPreferenceClickListener(new C48773Nai(obj, obj2, i));
    }

    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v20 */
    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        String str;
        String str2;
        QuickPromotionSettingsActivity quickPromotionSettingsActivity;
        ?? r4;
        String strA0i;
        NoA noA;
        FbUserSession fbUserSession;
        Context context;
        String strA00;
        EnumC46640MIw enumC46640MIw;
        String str3;
        Context context2;
        Class cls;
        switch (this.f2819$t) {
            case 0:
                LIX lix = (LIX) this.A00;
                noA = (NoA) lix.A02.get();
                fbUserSession = (FbUserSession) this.A01;
                context = lix.A00;
                strA00 = AbstractC22351AkC.A00(410);
                enumC46640MIw = EnumC46640MIw.BOTTOM_SHEET;
                str3 = "INTEGRITY_CONTEXT";
                C0M4 c0m4 = noA.A01;
                ((NG4) c0m4.get()).A04 = C52792Wy.A00("location", str3);
                ((NG4) c0m4.get()).A02 = strA00;
                ((NG4) c0m4.get()).A03 = C18O.A0e();
                C0M4 c0m42 = noA.A00;
                ((DialogInterfaceOnDismissListenerC42105JvY) c0m42.get()).A00(context, enumC46640MIw, noA);
                EZI ezi = new EZI(24);
                ezi.A0A("location", str3);
                NG4.A00(ezi, noA.A03, c0m4, strA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(ezi, "input");
                C84803wu c84803wu = new C84803wu(C45873Lld.class, "IXTDefaultTriggerMutation", null, "input", "fbandroid", -892796118, 96, 1827429331L, 1827429331L, false, true);
                ((C84783ws) c84803wu).A00 = graphQlQueryParamSetA0U;
                C1F6 c1f6 = new C1F6();
                ECG.A1R(c1f6, 109250890);
                ECG.A1R(c1f6, -338181066);
                ECG.A1R(c1f6, 1735518709);
                c1f6.build();
                C99824lL c99824lL = new C99824lL(c84803wu);
                c99824lL.A00 = C1CL.A02(fbUserSession);
                ((NG4) c0m4.get()).A01(EnumC46650MKc.FETCHING_START);
                C5LB c5lbA0b = AbstractC36439HSu.A0b(noA.A04);
                noA.A02.get();
                c5lbA0b.A04(new C188778v3(new C46069LpL(context, fbUserSession, (DialogInterfaceOnDismissListenerC42105JvY) c0m42.get(), (NG4) c0m4.get(), noA), 0), C1O9.A02(fbUserSession).A04(c99824lL), "FETCH_IXT_DEFAULT_NT_ACTION");
                return true;
            case 1:
                LIZ liz = (LIZ) this.A00;
                noA = (NoA) liz.A02.get();
                fbUserSession = (FbUserSession) this.A01;
                context = liz.A00;
                strA00 = "IXT_PLAYGROUND_EVENT";
                enumC46640MIw = EnumC46640MIw.DIALOG;
                str3 = "IXT_PLAYGROUND_TEMPLATE_TITLE_BODY";
                C0M4 c0m43 = noA.A01;
                ((NG4) c0m43.get()).A04 = C52792Wy.A00("location", str3);
                ((NG4) c0m43.get()).A02 = strA00;
                ((NG4) c0m43.get()).A03 = C18O.A0e();
                C0M4 c0m422 = noA.A00;
                ((DialogInterfaceOnDismissListenerC42105JvY) c0m422.get()).A00(context, enumC46640MIw, noA);
                EZI ezi2 = new EZI(24);
                ezi2.A0A("location", str3);
                NG4.A00(ezi2, noA.A03, c0m43, strA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U2.A01(ezi2, "input");
                C84803wu c84803wu2 = new C84803wu(C45873Lld.class, "IXTDefaultTriggerMutation", null, "input", "fbandroid", -892796118, 96, 1827429331L, 1827429331L, false, true);
                ((C84783ws) c84803wu2).A00 = graphQlQueryParamSetA0U2;
                C1F6 c1f62 = new C1F6();
                ECG.A1R(c1f62, 109250890);
                ECG.A1R(c1f62, -338181066);
                ECG.A1R(c1f62, 1735518709);
                c1f62.build();
                C99824lL c99824lL2 = new C99824lL(c84803wu2);
                c99824lL2.A00 = C1CL.A02(fbUserSession);
                ((NG4) c0m43.get()).A01(EnumC46650MKc.FETCHING_START);
                C5LB c5lbA0b2 = AbstractC36439HSu.A0b(noA.A04);
                noA.A02.get();
                c5lbA0b2.A04(new C188778v3(new C46069LpL(context, fbUserSession, (DialogInterfaceOnDismissListenerC42105JvY) c0m422.get(), (NG4) c0m43.get(), noA), 0), C1O9.A02(fbUserSession).A04(c99824lL2), "FETCH_IXT_DEFAULT_NT_ACTION");
                return true;
            case 2:
                C44989LIa c44989LIa = (C44989LIa) this.A00;
                ((C49434NoB) c44989LIa.A02.get()).A00(c44989LIa.A00, EnumC46640MIw.BOTTOM_SHEET, (FbUserSession) this.A01, "INTEGRITY_CONTEXT", "INFORM_TREATMENT_SEE_WHY", "10150001774955362", "SEE_WHY_BUTTON");
                return true;
            case 3:
                return ((C4GJ) AbstractC165617oR.A0o(this.A00)).A09(new L8H(this.A01, 11));
            case 4:
                AbstractC10200Or.A09(((Preference) this.A01).getContext(), (Intent) this.A00);
                return true;
            case 5:
                PaymentMethodsMessengerPayPreferences paymentMethodsMessengerPayPreferences = (PaymentMethodsMessengerPayPreferences) this.A00;
                PayPalBillingAgreement payPalBillingAgreement = (PayPalBillingAgreement) this.A01;
                paymentMethodsMessengerPayPreferences.A06.A00(preference);
                String str4 = payPalBillingAgreement.f3805id;
                String str5 = payPalBillingAgreement.emailId;
                PayPalBillingAgreement.Type type = payPalBillingAgreement.baType;
                String str6 = payPalBillingAgreement.cibConsentText;
                String str7 = payPalBillingAgreement.cibTermsUrl;
                boolean z = payPalBillingAgreement.isCibConversionNeeded;
                String str8 = payPalBillingAgreement.A01;
                boolean z2 = payPalBillingAgreement.A04;
                FbPayPaymentDefaultInfo fbPayPaymentDefaultInfo = payPalBillingAgreement.A00;
                boolean z3 = payPalBillingAgreement.A05;
                String str9 = payPalBillingAgreement.A02;
                PayPalBillingAgreement payPalBillingAgreement2 = new PayPalBillingAgreement();
                payPalBillingAgreement2.f3805id = str4;
                payPalBillingAgreement2.emailId = str5;
                payPalBillingAgreement2.baType = type;
                payPalBillingAgreement2.cibConsentText = str6;
                payPalBillingAgreement2.cibTermsUrl = str7;
                payPalBillingAgreement2.isCibConversionNeeded = z;
                payPalBillingAgreement2.A01 = str8;
                payPalBillingAgreement2.A03 = null;
                payPalBillingAgreement2.A04 = z2;
                payPalBillingAgreement2.A00 = fbPayPaymentDefaultInfo;
                payPalBillingAgreement2.A05 = z3;
                payPalBillingAgreement2.A02 = str9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                PaymentItemType paymentItemType = PaymentItemType.A0C;
                HashSet hashSetA0e = AbstractC93764aE.A0e("paymentItemType", hashSetA0x, hashSetA0x);
                PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A0n;
                HashSet hashSetA13 = AbstractC22362AkN.A13("paymentsFlowStep", hashSetA0e);
                PaymentsLoggingSessionData paymentsLoggingSessionDataA00 = NDK.A00(PaymentsFlowName.PAYMENT_SETTINGS);
                HashSet hashSetA132 = AbstractC22362AkN.A13("paymentsLoggingSessionData", hashSetA13);
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                HashSet hashSetA0e2 = AbstractC93764aE.A0e("paypal_billing_agreement", hashSetA0x2, hashSetA0x2);
                EditPayPalScreenExtraData editPayPalScreenExtraData = new EditPayPalScreenExtraData();
                editPayPalScreenExtraData.A02 = true;
                editPayPalScreenExtraData.A00 = payPalBillingAgreement2;
                editPayPalScreenExtraData.A01 = Collections.unmodifiableSet(hashSetA0e2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                HashSet hashSetA133 = AbstractC22362AkN.A13("simpleScreenExtraData", hashSetA132);
                PaymentsDecoratorParams paymentsDecoratorParamsA01 = PaymentsDecoratorParams.A01();
                HashSet hashSetA0p = AbstractC44815L6u.A0p(paymentsDecoratorParamsA01, "paymentsDecoratorParams", hashSetA133);
                PaymentsSimpleScreenParams paymentsSimpleScreenParams = new PaymentsSimpleScreenParams();
                paymentsSimpleScreenParams.A07 = false;
                paymentsSimpleScreenParams.A03 = paymentItemType;
                paymentsSimpleScreenParams.A00 = paymentsDecoratorParamsA01;
                paymentsSimpleScreenParams.A01 = paymentsFlowStep;
                paymentsSimpleScreenParams.A02 = paymentsLoggingSessionDataA00;
                paymentsSimpleScreenParams.A04 = null;
                paymentsSimpleScreenParams.A05 = editPayPalScreenExtraData;
                paymentsSimpleScreenParams.A06 = Collections.unmodifiableSet(hashSetA0p);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Context context3 = paymentMethodsMessengerPayPreferences.getContext();
                AnonymousClass066.A00(context3);
                Preconditions.checkNotNull(context3);
                Intent intentA0E = C18N.A0E(context3, PaymentsSimpleScreenActivity.class);
                intentA0E.putExtra("extra_screen_params", paymentsSimpleScreenParams);
                AbstractC10200Or.A06(paymentMethodsMessengerPayPreferences.A1Q(), intentA0E, 6);
                return true;
            case 6:
                M2Z m2z = (M2Z) this.A00;
                m2z.A04.A00(preference);
                m2z.A06.A01(SY0.A0K, MG5.P2P, AbstractC36435HSq.A1J((InterfaceC50614ObU) this.A01));
                return true;
            case 7:
                AbstractC10200Or.A06(((C62082rd) this.A00).A1Q(), (Intent) this.A01, 4);
                return true;
            case 8:
                M2Y m2y = (M2Y) this.A00;
                m2y.A04.A00(preference);
                MZF mzf = m2y.A06;
                AnonymousClass066.A00(m2y.A01);
                mzf.A02((PaymentTransaction) this.A01);
                return true;
            case 9:
                quickPromotionSettingsActivity = (QuickPromotionSettingsActivity) this.A01;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 98887);
                InterfaceC58382jU interfaceC58382jUA0X = ((C58342jQ) C272118f.A01(131098)).A0X(fbUserSession2, "11042");
                r4 = 1;
                r4 = 1;
                if (interfaceC58382jUA0X instanceof AbstractC120575mF) {
                    int i = 0;
                    for (QuickPromotionDefinition quickPromotionDefinition : ((AbstractC120575mF) interfaceC58382jUA0X).A00.A06()) {
                        i++;
                        for (EnumC124815uB enumC124815uB : EnumC124815uB.values()) {
                            ((C124825uC) C273418w.A0D(c273418wA02)).A03(enumC124815uB, quickPromotionDefinition._promotionId);
                        }
                        QuickPromotionDefinition.BooleanFilter booleanFilter = quickPromotionDefinition.booleanFilter;
                        if (booleanFilter != null) {
                            QuickPromotionSettingsActivity.A06(quickPromotionSettingsActivity, booleanFilter.A00);
                        }
                    }
                    strA0i = AbstractC10760Rg.A0i("Cleared NXX counter data for ", " promotion(s)", i);
                } else {
                    strA0i = "No NXX controller found";
                }
                AbstractC165607oQ.A1G(quickPromotionSettingsActivity, strA0i, r4);
                return r4;
            case 10:
                quickPromotionSettingsActivity = (QuickPromotionSettingsActivity) this.A01;
                C0M4 c0m44 = quickPromotionSettingsActivity.A04.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m44);
                C28051Cd c28051Cd = AbstractC121185nL.A00;
                r4 = 1;
                C24750yX.A0G(fbSharedPreferencesA0R, 1);
                C48c c48cEdit = fbSharedPreferencesA0R.edit();
                c48cEdit.Cph(AbstractC121185nL.A05);
                c48cEdit.commit();
                FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m44);
                C24750yX.A0G(fbSharedPreferencesA0R2, 1);
                C48c c48cEdit2 = fbSharedPreferencesA0R2.edit();
                c48cEdit2.Cph(AbstractC121185nL.A04);
                c48cEdit2.commit();
                strA0i = "Delay reset";
                AbstractC165607oQ.A1G(quickPromotionSettingsActivity, strA0i, r4);
                return r4;
            case 11:
                QuickPromotionSettingsActivity quickPromotionSettingsActivity2 = (QuickPromotionSettingsActivity) this.A01;
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(quickPromotionSettingsActivity2.A04);
                C28051Cd c28051Cd2 = AbstractC121185nL.A00;
                C24750yX.A0G(fbSharedPreferencesA0B, 0);
                C48c c48cEdit3 = fbSharedPreferencesA0B.edit();
                c48cEdit3.Cph(AbstractC121185nL.A03);
                c48cEdit3.commit();
                AbstractC165607oQ.A1G(quickPromotionSettingsActivity2, "Reset Force Modes", 1);
                QuickPromotionSettingsActivity.A05((FbUserSession) this.A00, quickPromotionSettingsActivity2);
                return true;
            case 12:
                QuickPromotionTriggersActivity quickPromotionTriggersActivity = (QuickPromotionTriggersActivity) this.A01;
                InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A00;
                C58342jQ c58342jQ = (C58342jQ) C273418w.A0D(quickPromotionTriggersActivity.A01);
                FbUserSession fbUserSession3 = quickPromotionTriggersActivity.A00;
                if (fbUserSession3 != null) {
                    InterfaceC165337nn interfaceC165337nn = (InterfaceC165337nn) c58342jQ.A0T(fbUserSession3, interstitialTrigger, InterfaceC165337nn.class);
                    if (interfaceC165337nn == null) {
                        str = "Empty Trigger";
                        str2 = "There are no eligible promotions associated with this trigger.";
                    } else {
                        FbUserSession fbUserSession4 = quickPromotionTriggersActivity.A00;
                        if (fbUserSession4 != null) {
                            Intent intentAu6 = interfaceC165337nn.Au6(quickPromotionTriggersActivity, fbUserSession4);
                            if (intentAu6 != null) {
                                try {
                                    if (!(interfaceC165337nn instanceof C60992pd)) {
                                        AbstractC22362AkN.A15(quickPromotionTriggersActivity, intentAu6, quickPromotionTriggersActivity.A02);
                                        return false;
                                    }
                                    C60992pd c60992pd = (C60992pd) interfaceC165337nn;
                                    FbUserSession fbUserSession5 = quickPromotionTriggersActivity.A00;
                                    if (fbUserSession5 == null) {
                                        C24750yX.A0O("fbUserSession");
                                        throw C0RU.createAndThrow();
                                    }
                                    c60992pd.A09(quickPromotionTriggersActivity, intentAu6, fbUserSession5);
                                    return false;
                                } catch (ActivityNotFoundException unused) {
                                    C41804Jnv c41804Jnv = new C41804Jnv(quickPromotionTriggersActivity);
                                    c41804Jnv.A0B("Invalid Intent from Interstitial Controller");
                                    c41804Jnv.A0A("The interstitial controller is broken and returning an invalid intent.");
                                    c41804Jnv.A08(new GTN(), "Close");
                                    c41804Jnv.A01();
                                    return false;
                                }
                            }
                            str = "Null Intent";
                            str2 = "There was a QP interstitial but the intent was null.";
                        }
                    }
                    C41804Jnv c41804Jnv2 = new C41804Jnv(quickPromotionTriggersActivity);
                    c41804Jnv2.A0B(str);
                    c41804Jnv2.A0A(str2);
                    c41804Jnv2.A08(new GTN(), "Close");
                    c41804Jnv2.A01();
                    return false;
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            case 13:
                C1BN.A0G(AbstractC272018e.A06(65552));
                C55Z c55z = (C55Z) this.A01;
                C24750yX.A0G(C0RG.A0N, 1);
                if (C55Z.A00(c55z)) {
                    return true;
                }
                C0M4 c0m45 = c55z.A00.A00;
                if (c0m45.get() == null) {
                    return true;
                }
                ((C1079655a) c0m45.get()).A03(C0RG.A0C);
                return true;
            case 14:
                AbstractC36435HSq.A13(((LIU) this.A00).A00).A0C((FbUserSession) this.A01, "internal_settings");
                return true;
            case 15:
                context2 = (Context) this.A01;
                cls = ZeroUrlDebugActivity.class;
                AbstractC10200Or.A09(context2, C18N.A0E(context2, cls));
                return true;
            case 16:
                context2 = (Context) this.A01;
                cls = ZeroGatekeepersDebugActivity.class;
                AbstractC10200Or.A09(context2, C18N.A0E(context2, cls));
                return true;
            default:
                context2 = (Context) this.A01;
                cls = ZeroE2ETestActivity.class;
                AbstractC10200Or.A09(context2, C18N.A0E(context2, cls));
                return true;
        }
    }

    public C48773Nai(Object obj, Object obj2, int i) {
        this.f2819$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }
}
