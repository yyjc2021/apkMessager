package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.locale.Country;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.form.PaymentSectionsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.webview.model.PaymentsWebViewOnlinePaymentParams;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nvp */
/* loaded from: classes9.dex */
public final class C49731Nvp implements OUM {
    public final C0M4 A00 = AbstractC93744aC.A0G();
    public final NLC A02 = (NLC) AbstractC272018e.A05(132114);
    public final C6UO A01 = AbstractC36440HSv.A0Q();
    public final N6G A03 = (N6G) AbstractC272018e.A05(132151);

    /* JADX WARN: Removed duplicated region for block: B:70:0x002c  */
    @Override // p000X.OUM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C62082rd Apl(FbUserSession fbUserSession, FbFragmentActivity fbFragmentActivity, C58462jc c58462jc) {
        C0NH c0nhA0I;
        String str;
        String str2;
        Bundle bundleA0G;
        C62082rd ltx;
        String str3;
        String strA1M = c58462jc.A1M();
        if (strA1M != null) {
            switch (strA1M.hashCode()) {
                case -2146965506:
                    str3 = "NUX_INTRO";
                    if (strA1M.equals(str3)) {
                        bundleA0G = C18N.A0G();
                        NQ3.A07(bundleA0G, c58462jc, AbstractC36434HSp.A00(377));
                        ltx = new C37782HxO();
                        ltx.setArguments(bundleA0G);
                        break;
                    }
                    break;
                case -1235088429:
                    str3 = "IDV_PENDING";
                    if (strA1M.equals(str3)) {
                    }
                    break;
                case -508139301:
                    if (strA1M.equals("SETUP_COMPLETE")) {
                        break;
                    }
                    break;
                case 72347:
                    if (strA1M.equals("IDV")) {
                        String string = AbstractC22356AkH.A0A(Uri.parse(c58462jc.A0t(1673442792)).buildUpon(), "session_id", this.A01.A00.A04).toString();
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        C2N6.A07(string, "redirectUrl");
                        String strA0t = c58462jc.A0t(-792844987);
                        C2N6.A07(strA0t, "successDismissUrl");
                        String strA0t2 = c58462jc.A0t(-759421154);
                        C2N6.A07(strA0t2, "failureDismissUrl");
                        PaymentsWebViewParams paymentsWebViewParams = new PaymentsWebViewParams(null, null, new PaymentsWebViewOnlinePaymentParams(null, strA0t2, "", string, strA0t, true), C18N.A0g(), true, "", AbstractC93764aE.A0e("paymentsWebViewOnlinePaymentParams", hashSetA0x, hashSetA0x));
                        bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("payments_webview_params", paymentsWebViewParams);
                        ltx = new LTC();
                        ltx.setArguments(bundleA0G);
                        break;
                    }
                    break;
                case 2163908:
                    if (strA1M.equals("FORM")) {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jc, C58462jc.class, 947936814, -1321551970);
                        while (c4ggA0T.hasNext()) {
                            builderA0x.add((Object) C58462jc.A06(ECF.A0S(c4ggA0T)));
                        }
                        ImmutableList.m410of();
                        ImmutableList immutableListBuild = builderA0x.build();
                        C2N6.A07(immutableListBuild, "sections");
                        PaymentSectionsParams paymentSectionsParams = new PaymentSectionsParams();
                        C2N6.A07(immutableListBuild, "sections");
                        paymentSectionsParams.A00 = immutableListBuild;
                        bundleA0G = ECG.A07();
                        bundleA0G.putParcelable("payment_sections_params_key", paymentSectionsParams);
                        ltx = new C37759Hwz();
                        ltx.setArguments(bundleA0G);
                        break;
                    }
                    break;
                case 466386380:
                    if (strA1M.equals("PSD_AGREEMENT")) {
                        ltx = new C37764Hx4();
                        bundleA0G = C18N.A0G();
                        bundleA0G.putString(AbstractC36434HSp.A00(364), c58462jc.A0t(1565137706));
                        ltx.setArguments(bundleA0G);
                        break;
                    }
                    break;
                case 1855593394:
                    if (strA1M.equals("CREATE_PIN")) {
                        C48205Mvu c48205Mvu = new C48205Mvu(EnumC46577MGe.A02);
                        c48205Mvu.A0G = false;
                        c48205Mvu.A0F = true;
                        PaymentPinParams paymentPinParams = new PaymentPinParams(c48205Mvu);
                        bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("payment_pin_params", paymentPinParams);
                        ltx = new LTX();
                        ltx.setArguments(bundleA0G);
                        break;
                    }
                    break;
                case 1992651992:
                    if (strA1M.equals("ADD_PAYMENT_METHOD")) {
                        C7BY c7by = this.A01.A00;
                        if (c7by != null) {
                            String string2 = fbFragmentActivity.getString(2132030147);
                            String str4 = NLC.A01(fbFragmentActivity) ? "p2p_receive" : "p2p_send";
                            PaymentsFlowName paymentsFlowName = NLC.A01(fbFragmentActivity) ? PaymentsFlowName.P2P_RECEIVE : PaymentsFlowName.P2P_SEND_OR_REQUEST;
                            NDK ndk = new NDK();
                            ndk.A00 = paymentsFlowName;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ndk.A02 = c7by.A04;
                            CardFormAnalyticsParams cardFormAnalyticsParams = new CardFormAnalyticsParams(PaymentsFlowStep.A03, new PaymentsLoggingSessionData(ndk), str4);
                            PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
                            PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(paymentsDecoratorAnimation);
                            String string3 = fbFragmentActivity.getString(2132023202);
                            CardFormStyle cardFormStyle = CardFormStyle.P2P_PAY_ADD;
                            PaymentItemType paymentItemType = PaymentItemType.A0C;
                            new PaymentsDecoratorParams(paymentsDecoratorAnimation);
                            Parcelable.Creator creator = Country.CREATOR;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            CardFormStyleParams cardFormStyleParams = new CardFormStyleParams(paymentsDecoratorParams, string3, string2, true, false, false, false, true);
                            NewCreditCardOption newCreditCardOption = new NewCreditCardOption(null, null, AbstractC47592Mkw.A01, null, null, null);
                            Country countryA00 = Country.A00(null, c58462jc.A0t(1481071862));
                            if (countryA00 == null) {
                                countryA00 = Country.A01;
                            }
                            break;
                        } else {
                            c0nhA0I = C18N.A0I(this.A00);
                            str = "PhaseStepFragmentFactory";
                            str2 = "Session data null in phase activity for add payment method";
                            break;
                        }
                    }
                    break;
            }
            return null;
        }
        c0nhA0I = C18N.A0I(this.A00);
        str = "PhaseStepFragmentFactory";
        str2 = "Step type is missing for payment phase";
        c0nhA0I.DBI(str, str2);
        return null;
    }
}
