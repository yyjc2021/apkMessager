package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import com.facebook.payments.checkout.errors.model.CallToAction;
import com.facebook.payments.checkout.errors.model.PaymentsError;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class N2J {
    public Context A00;
    public C1Ae A01;
    public C48044Mse A02;
    public NMB A03;

    public static final EnumC46672MKy A00(String str) {
        for (InterfaceC50449OTe interfaceC50449OTe : (InterfaceC50449OTe[]) EnumC46672MKy.A00.toArray(new EnumC46672MKy[0])) {
            if (((String) interfaceC50449OTe.getValue()).equalsIgnoreCase(str)) {
                return (EnumC46672MKy) interfaceC50449OTe;
            }
        }
        throw AnonymousClass001.A0O();
    }

    public final PaymentsErrorActionDialog A01(C58462jc c58462jc, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType) throws Resources.NotFoundException {
        EnumC46669MKv enumC46669MKv;
        C40883JWm c40883JWm;
        String strA0u;
        String strA0s;
        String strA0u2;
        String strA0s2;
        C24750yX.A0I(c58462jc, paymentItemType);
        C48044Mse c48044Mse = this.A02;
        C48404N3c c48404N3c = new C48404N3c();
        c48404N3c.A00 = c58462jc.getIntValue(1635686852);
        String strA0t = c58462jc.A0t(-817778335);
        if (strA0t == null) {
            strA0t = AbstractC93744aC.A0k(c48044Mse.A02.A00.getResources(), 2132030274);
        }
        c48404N3c.A03(strA0t);
        String strA0k = AbstractC44810L6p.A0k(c58462jc);
        if (strA0k == null) {
            strA0k = AbstractC93744aC.A0k(c48044Mse.A02.A00.getResources(), 2132021634);
        }
        c48404N3c.A02(strA0k);
        String strA0v = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentsUserFacingErrorImage", 100313435);
        if (strA0v != null) {
            String strValueOf = String.valueOf(strA0v);
            for (InterfaceC50449OTe interfaceC50449OTe : (InterfaceC50449OTe[]) EnumC46669MKv.A00.toArray(new EnumC46669MKv[0])) {
                if (((String) interfaceC50449OTe.getValue()).equalsIgnoreCase(strValueOf)) {
                    enumC46669MKv = (EnumC46669MKv) interfaceC50449OTe;
                }
            }
            throw AnonymousClass001.A0O();
        }
        enumC46669MKv = EnumC46669MKv.A02;
        c48404N3c.A03 = enumC46669MKv;
        c48404N3c.A01(paymentItemType);
        String strA0v2 = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentsFlowStep", -1499968707);
        if (strA0v2 == null) {
            strA0v2 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
        }
        c48404N3c.A08 = strA0v2;
        C2N6.A07(strA0v2, "flowStep");
        c48404N3c.A07 = c58462jc.A0t(747380345);
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -867242413, 396204042);
        if (ht4A0J == null || (strA0u2 = ht4A0J.A0u(GraphQLStringDefUtil.A00(), "GraphQLPaymentsUserFacingErrorCallToActionType")) == null || (strA0s2 = ht4A0J.A0s()) == null) {
            c40883JWm = new C40883JWm();
        } else {
            c40883JWm = new C40883JWm();
            c40883JWm.A00(A00(String.valueOf(strA0u2)));
            c40883JWm.A02 = ht4A0J.A0t(3321850);
            c40883JWm.A01 = strA0s2;
        }
        c48404N3c.A00(new CallToAction(c40883JWm));
        HT4 ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, -869054267, -824603757);
        CallToAction callToAction = null;
        if (ht4A0J2 != null && (strA0u = ht4A0J2.A0u(GraphQLStringDefUtil.A00(), "GraphQLPaymentsUserFacingErrorCallToActionType")) != null && (strA0s = ht4A0J2.A0s()) != null) {
            C40883JWm c40883JWm2 = new C40883JWm();
            c40883JWm2.A00(A00(String.valueOf(strA0u)));
            c40883JWm2.A02 = ht4A0J2.A0t(3321850);
            c40883JWm2.A01 = strA0s;
            callToAction = new CallToAction(c40883JWm2);
        }
        c48404N3c.A02 = callToAction;
        PaymentsError paymentsError = new PaymentsError(c48404N3c);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("extra_payment_error_model", paymentsError);
        bundleA0G.putParcelable("extra_payment_logging_session_data", paymentsLoggingSessionData);
        PaymentsErrorActionDialog paymentsErrorActionDialog = new PaymentsErrorActionDialog();
        paymentsErrorActionDialog.setArguments(bundleA0G);
        return paymentsErrorActionDialog;
    }

    public final PaymentsErrorActionDialog A02(PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, Throwable th) throws Resources.NotFoundException {
        C48404N3c c48404N3c;
        String string;
        PaymentsError paymentsError;
        AbstractC38141kx abstractC38141kxA0F;
        C48044Mse c48044Mse;
        AbstractC93764aE.A13(th, paymentItemType, paymentsLoggingSessionData);
        C79183m8 c79183m8 = (C79183m8) AbstractC059703u.A01(C79183m8.class, th);
        if (c79183m8 != null) {
            ApiErrorResult apiErrorResultAnZ = c79183m8.AnZ();
            C24750yX.A0C(apiErrorResultAnZ);
            try {
                abstractC38141kxA0F = new C47P().A0F(apiErrorResultAnZ.A02());
                c48044Mse = this.A02;
                AbstractC93754aD.A1J(abstractC38141kxA0F);
            } catch (IOException | IllegalArgumentException | NullPointerException e) {
                if (e instanceof IllegalArgumentException) {
                    this.A03.A05(PaymentsFlowStep.A2X, paymentsLoggingSessionData, th);
                }
                ApiErrorResult apiErrorResult = c79183m8.result;
                String strA0k = apiErrorResult.mErrorUserTitle;
                string = apiErrorResult.A04();
                GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(c79183m8);
                if (strA0k == null && graphQLErrorFromException != null) {
                    strA0k = graphQLErrorFromException.summary;
                }
                if (string == null && graphQLErrorFromException != null) {
                    string = graphQLErrorFromException.description;
                }
                c48404N3c = new C48404N3c();
                if (strA0k == null) {
                    strA0k = AbstractC93744aC.A0k(this.A00.getResources(), 2132020053);
                }
                c48404N3c.A03(strA0k);
                if (string == null) {
                    string = AbstractC93744aC.A0k(this.A00.getResources(), 2132020052);
                }
            }
            if (!abstractC38141kxA0F.A0d("payments_error")) {
                throw C18N.A0k();
            }
            Object objA0Q = c48044Mse.A01.A0Q(PaymentsError.class, abstractC38141kxA0F.A0F("payments_error"));
            C24750yX.A0C(objA0Q);
            PaymentsError paymentsError2 = (PaymentsError) objA0Q;
            C48404N3c c48404N3c2 = new C48404N3c();
            c48404N3c2.A09 = AnonymousClass001.A0x();
            C2N6.A06(paymentsError2);
            c48404N3c2.A00 = paymentsError2.A00;
            c48404N3c2.A05 = paymentsError2.A05;
            c48404N3c2.A06 = paymentsError2.A06;
            c48404N3c2.A07 = paymentsError2.A07;
            c48404N3c2.A08 = paymentsError2.A08;
            c48404N3c2.A03 = paymentsError2.A03;
            c48404N3c2.A04 = paymentsError2.A04;
            c48404N3c2.A01 = paymentsError2.A01;
            c48404N3c2.A02 = paymentsError2.A02;
            c48404N3c2.A09 = C18N.A0y(paymentsError2.A09);
            c48404N3c2.A01(paymentItemType);
            paymentsError = new PaymentsError(c48404N3c2);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_payment_error_model", paymentsError);
            bundleA0G.putParcelable("extra_payment_logging_session_data", paymentsLoggingSessionData);
            PaymentsErrorActionDialog paymentsErrorActionDialog = new PaymentsErrorActionDialog();
            paymentsErrorActionDialog.setArguments(bundleA0G);
            return paymentsErrorActionDialog;
        }
        C48044Mse c48044Mse2 = this.A02;
        c48404N3c = new C48404N3c();
        Context context = c48044Mse2.A00;
        c48404N3c.A03(context.getResources().getString(2132030274));
        string = context.getResources().getString(2132021634);
        c48404N3c.A02(string);
        c48404N3c.A00(new CallToAction(new C40883JWm()));
        paymentsError = new PaymentsError(c48404N3c);
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putParcelable("extra_payment_error_model", paymentsError);
        bundleA0G2.putParcelable("extra_payment_logging_session_data", paymentsLoggingSessionData);
        PaymentsErrorActionDialog paymentsErrorActionDialog2 = new PaymentsErrorActionDialog();
        paymentsErrorActionDialog2.setArguments(bundleA0G2);
        return paymentsErrorActionDialog2;
    }
}
