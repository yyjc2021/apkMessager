package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsCoreClientData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.picker.model.CoreClientData;

/* renamed from: X.Nwh */
/* loaded from: classes9.dex */
public final class C49745Nwh implements OUQ {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Nwp A02;
    public final /* synthetic */ PaymentMethodsPickerRunTimeData A03;
    public final /* synthetic */ String A04;

    public C49745Nwh(FbUserSession fbUserSession, Nwp nwp, PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData, String str, int i) {
        this.A02 = nwp;
        this.A01 = fbUserSession;
        this.A03 = paymentMethodsPickerRunTimeData;
        this.A00 = i;
        this.A04 = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x005c, code lost:
    
        if (r5.A01().isEmpty() == false) goto L45;
     */
    @Override // p000X.OUQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void BzN(CoreClientData coreClientData) {
        PaymentMethodsCoreClientData paymentMethodsCoreClientData = (PaymentMethodsCoreClientData) coreClientData;
        Nwp nwp = this.A02;
        PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = (PaymentMethodsPickerScreenConfig) this.A03.A01;
        int i = this.A00;
        String str = this.A04;
        PaymentMethodsInfo paymentMethodsInfo = paymentMethodsCoreClientData.A00;
        if (i == 1) {
            if (!AbstractC29281Ij.A0A(str) && paymentMethodsInfo.A00(str) != null) {
                if (paymentMethodsPickerScreenConfig != null) {
                    if (paymentMethodsPickerScreenConfig.A00.A01) {
                        if (paymentMethodsInfo.A02().isEmpty()) {
                        }
                    }
                }
                nwp.A02(paymentMethodsInfo.A00(str));
            }
            C18N.A0I(nwp.A00).DBI("PaymentMethodsPickerScreenOnActivityResultHandler", String.format("Added credential %s was not returned by server as an available payment method", str));
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_reset_data", paymentMethodsCoreClientData);
            nwp.A07.A05(new C47959MrA(bundleA0G, C0RG.A0Y));
        }
        PaymentMethod paymentMethodA00 = paymentMethodsInfo.A00(str);
        NMB nmb = nwp.A03;
        PaymentsLoggingSessionData paymentsLoggingSessionData = paymentMethodsPickerScreenConfig.A00.analyticsParams.paymentsLoggingSessionData;
        PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A06;
        if (paymentMethodA00 != null) {
            nmb.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_success");
            nwp.A02(paymentMethodsInfo.A00(str));
        } else {
            nmb.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_fail");
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putParcelable("extra_reset_data", paymentMethodsCoreClientData);
            nwp.A07.A05(new C47959MrA(bundleA0G2, C0RG.A0Y));
        }
    }
}
