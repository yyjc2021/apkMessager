package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.messenger.core.prefs.method.verification.PaymentMethodVerificationHostActivity;
import com.facebook.payments.p2p.messenger.core.share.PaymentEligibleShareExtras;
import com.facebook.payments.p2p.service.model.transactions.CancelPaymentTransactionParams;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NvK implements HQK {

    /* renamed from: $t */
    public final int f2945$t;
    public final Object A00;

    public NvK(Object obj, int i) {
        this.f2945$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.fragment.app.Fragment] */
    @Override // p000X.HQK
    public void BtE() {
        FbFragmentActivity fbFragmentActivity;
        LT3 lt3;
        switch (this.f2945$t) {
            case 0:
                PaymentMethodVerificationHostActivity.A1E((PaymentMethodVerificationHostActivity) this.A00);
                return;
            case 1:
                PaymentMethodVerificationHostActivity.A1F((PaymentMethodVerificationHostActivity) this.A00);
                return;
            case 2:
            case 3:
                PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity = (PaymentMethodVerificationHostActivity) this.A00;
                PaymentMethodVerificationHostActivity.A1C(paymentMethodVerificationHostActivity);
                fbFragmentActivity = paymentMethodVerificationHostActivity;
                break;
            case 4:
                fbFragmentActivity = (FbFragmentActivity) this.A00;
                break;
            case 5:
            case 11:
                return;
            case 6:
                LT3 lt32 = (LT3) this.A00;
                C45068LNl c45068LNlA00 = C45068LNl.A00(AbstractC44810L6p.A09(lt32.A0C));
                MPF mpf = lt32.A03;
                AnonymousClass066.A00(mpf);
                C45075LNs.A06(c45068LNlA00, "p2p_mobile_browser_risk_cancel", AbstractC44811L6q.A0k(mpf.A00).equals(lt32.A07) ? "p2p_receive" : "p2p_send");
                lt3 = lt32;
                FragmentActivity activity = lt3.getActivity();
                AnonymousClass066.A00(activity);
                activity.finish();
                return;
            case 7:
            case 8:
            case 9:
            default:
                lt3 = (Fragment) this.A00;
                FragmentActivity activity2 = lt3.getActivity();
                AnonymousClass066.A00(activity2);
                activity2.finish();
                return;
            case 10:
                NPb nPb = (NPb) this.A00;
                nPb.A05 = false;
                nPb.A03.A1b();
                return;
        }
        AbstractC44814L6t.A1B(fbFragmentActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HQK
    public void CH8() {
        Activity activityA1Q;
        PaymentRiskVerificationActivity paymentRiskVerificationActivity;
        PaymentRiskVerificationActivity paymentRiskVerificationActivity2;
        switch (this.f2945$t) {
            case 1:
                PaymentMethodVerificationHostActivity.A1F((PaymentMethodVerificationHostActivity) this.A00);
                break;
            case 2:
            case 3:
                PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity = (PaymentMethodVerificationHostActivity) this.A00;
                PaymentMethodVerificationHostActivity.A1C(paymentMethodVerificationHostActivity);
                paymentRiskVerificationActivity2 = paymentMethodVerificationHostActivity;
                paymentRiskVerificationActivity2.setResult(-1);
                paymentRiskVerificationActivity = paymentRiskVerificationActivity2;
                paymentRiskVerificationActivity.finish();
                break;
            case 4:
                PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity2 = (PaymentMethodVerificationHostActivity) this.A00;
                PaymentEligibleShareExtras paymentEligibleShareExtras = paymentMethodVerificationHostActivity2.A07;
                if (paymentEligibleShareExtras == null || paymentEligibleShareExtras.A02 == -1) {
                    AbstractC44812L6r.A0o(paymentMethodVerificationHostActivity2.A0F).A0B(paymentMethodVerificationHostActivity2, C18N.A0E(paymentMethodVerificationHostActivity2, PaymentsPreferenceActivity.class));
                    paymentRiskVerificationActivity2 = paymentMethodVerificationHostActivity2;
                } else {
                    ((MZF) paymentMethodVerificationHostActivity2.A04.get()).A01(SY0.A0K, MG5.P2P, Long.toString(paymentMethodVerificationHostActivity2.A07.A02));
                    paymentRiskVerificationActivity2 = paymentMethodVerificationHostActivity2;
                }
                paymentRiskVerificationActivity2.setResult(-1);
                paymentRiskVerificationActivity = paymentRiskVerificationActivity2;
                paymentRiskVerificationActivity.finish();
                break;
            case 5:
                PaymentRiskVerificationActivity paymentRiskVerificationActivity3 = (PaymentRiskVerificationActivity) this.A00;
                NjN njN = paymentRiskVerificationActivity3.A04;
                FbUserSession fbUserSessionA2g = paymentRiskVerificationActivity3.A2g();
                String str = paymentRiskVerificationActivity3.A03;
                Bundle bundleA0G = C18N.A0G();
                CancelPaymentTransactionParams cancelPaymentTransactionParams = new CancelPaymentTransactionParams();
                cancelPaymentTransactionParams.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bundleA0G.putParcelable("CancelPaymentTransactionParams", cancelPaymentTransactionParams);
                C1ER c1erA01 = C1EO.A01(bundleA0G, fbUserSessionA2g, AbstractC93744aC.A0C(njN), njN.A09, C18M.A00(341), 0, 1053576392);
                c1erA01.A0A = true;
                C1ER.A00(c1erA01, true);
                paymentRiskVerificationActivity = paymentRiskVerificationActivity3;
                paymentRiskVerificationActivity.finish();
                break;
            case 6:
                BtE();
                break;
            case 8:
                Intent intentA0C = AbstractC93734aB.A0C();
                AbstractC44814L6t.A11(intentA0C, "https://m.facebook.com/help/contact/370238886476028");
                LSk lSk = (LSk) this.A00;
                AbstractC44811L6q.A0t(intentA0C, lSk, AbstractC36435HSq.A10(lSk.A01).A03());
                activityA1Q = lSk.getActivity();
                AnonymousClass066.A00(activityA1Q);
                activityA1Q.finish();
                break;
            case 10:
                NPb nPb = (NPb) this.A00;
                nPb.A05 = false;
                nPb.A03.A1b();
                if (nPb.A04 != null) {
                    Preconditions.checkNotNull(CardFormParams.A01(nPb));
                    Intent intentAtz = CardFormParams.A03(nPb.A02, (C46842MSk) nPb.A00.get()).Atz(nPb.A02);
                    if (intentAtz != null) {
                        nPb.A04.A03(intentAtz);
                        break;
                    }
                }
                break;
            case 11:
                LTG ltg = (LTG) this.A00;
                NMB nmb = ltg.A0a;
                nmb.A07(((ShippingCommonParams) ltg.A0D).paymentsLoggingSessionData, "do_not_save", "button_name");
                ShippingCommonParams shippingCommonParams = (ShippingCommonParams) ltg.A0D;
                nmb.A04(shippingCommonParams.paymentsFlowStep, shippingCommonParams.paymentsLoggingSessionData, "payflows_click");
                activityA1Q = ltg.A1Q();
                activityA1Q.finish();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.fragment.app.Fragment] */
    @Override // p000X.HQK
    public void CIE() {
        FbFragmentActivity fbFragmentActivity;
        LT3 lt3;
        switch (this.f2945$t) {
            case 0:
                PaymentMethodVerificationHostActivity.A1E((PaymentMethodVerificationHostActivity) this.A00);
                return;
            case 1:
                PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity = (PaymentMethodVerificationHostActivity) this.A00;
                paymentMethodVerificationHostActivity.A0E.get();
                AbstractC44812L6r.A0o(paymentMethodVerificationHostActivity.A0F).A0A(paymentMethodVerificationHostActivity, AbstractC44812L6r.A08(paymentMethodVerificationHostActivity, new C48205Mvu(EnumC46577MGe.A02)), 1002);
                return;
            case 2:
                PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity2 = (PaymentMethodVerificationHostActivity) this.A00;
                Intent intentA1A = PaymentMethodVerificationHostActivity.A1A(paymentMethodVerificationHostActivity2);
                PaymentMethodVerificationHostActivity.A1D(paymentMethodVerificationHostActivity2);
                AbstractC44812L6r.A0o(paymentMethodVerificationHostActivity2.A0F).A0B(paymentMethodVerificationHostActivity2, intentA1A);
                fbFragmentActivity = paymentMethodVerificationHostActivity2;
                break;
            case 3:
                PaymentMethodVerificationHostActivity.A1B((PaymentMethodVerificationHostActivity) this.A00);
                return;
            case 4:
                fbFragmentActivity = (FbFragmentActivity) this.A00;
                break;
            case 5:
                return;
            case 6:
                LT3 lt32 = (LT3) this.A00;
                String strLocaleSafe = lt32.A06;
                if (strLocaleSafe == null) {
                    C47956Mr7 c47956Mr7 = lt32.A04;
                    AnonymousClass066.A00(c47956Mr7);
                    String str = lt32.A08;
                    Long lValueOf = Long.valueOf(AbstractC93734aB.A07(c47956Mr7.A00.now()));
                    StringBuilder sbA0l = AnonymousClass001.A0l(10);
                    int i = 0;
                    do {
                        sbA0l.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(c47956Mr7.A01.nextInt(62)));
                        i++;
                    } while (i < 10);
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/p2p/verify/?id=%s&source=orca_android&ts=%d&seed=%s", str, lValueOf, sbA0l.toString());
                }
                Uri uriBuild = Uri.parse(strLocaleSafe).buildUpon().build();
                C14530dk c14530dk = new C14530dk();
                Context context = lt32.getContext();
                AnonymousClass066.A00(context);
                c14530dk.Bd4(context, uriBuild);
                lt3 = lt32;
                FragmentActivity activity = lt3.getActivity();
                AnonymousClass066.A00(activity);
                activity.finish();
                return;
            case 7:
            case 8:
            case 9:
            default:
                lt3 = (Fragment) this.A00;
                FragmentActivity activity2 = lt3.getActivity();
                AnonymousClass066.A00(activity2);
                activity2.finish();
                return;
            case 10:
                NPb nPb = (NPb) this.A00;
                nPb.A05 = false;
                nPb.A03.A1b();
                return;
            case 11:
                LTG ltg = (LTG) this.A00;
                NMB nmb = ltg.A0a;
                nmb.A07(((ShippingCommonParams) ltg.A0D).paymentsLoggingSessionData, "save", "button_name");
                ShippingCommonParams shippingCommonParams = (ShippingCommonParams) ltg.A0D;
                nmb.A04(shippingCommonParams.paymentsFlowStep, shippingCommonParams.paymentsLoggingSessionData, "payflows_click");
                C47820Mon c47820Mon = ltg.A09;
                if (c47820Mon != null) {
                    c47820Mon.A00.A02.A1X();
                    return;
                }
                return;
        }
        AbstractC44814L6t.A1B(fbFragmentActivity);
    }
}
