package p000X;

import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* loaded from: classes9.dex */
public final class NNb {
    public final NMB A01 = AbstractC44814L6t.A0X();
    public final C0M4 A00 = C271818c.A00(49324);

    public static PaymentsFlowStep A00(EnumC46577MGe enumC46577MGe) {
        switch (MjS.A00[enumC46577MGe.ordinal()]) {
            case 1:
                return PaymentsFlowStep.A0Y;
            case 2:
                return PaymentsFlowStep.A0X;
            case 3:
                return PaymentsFlowStep.A2c;
            case 4:
                return PaymentsFlowStep.A0H;
            case 5:
                return PaymentsFlowStep.A0i;
            case 6:
                return PaymentsFlowStep.A0j;
            case 7:
                return PaymentsFlowStep.A1s;
            case 8:
                return PaymentsFlowStep.A0r;
            default:
                return PaymentsFlowStep.A0s;
        }
    }

    public static String A01(EnumC46577MGe enumC46577MGe) {
        switch (MjS.A00[enumC46577MGe.ordinal()]) {
            case 1:
                return "set_new_pin_nux_page";
            case 2:
                return "set_new_pin_page";
            case 3:
                return "verify_pin_page";
            case 4:
                return "change_pin_page";
            case 5:
            case 6:
                return "initiate_disable_pin_page";
            case 7:
                return "reset_pin_page";
            case 8:
                return "pin_enabled";
            default:
                return enumC46577MGe.name();
        }
    }

    public static void A02(NNb nNb, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType) {
        if (paymentItemType != null) {
            nNb.A01.A06(paymentsLoggingSessionData, paymentItemType.mValue, "product");
        }
    }

    public void A03(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData) {
        if (paymentsLoggingSessionData != null) {
            NMB nmb = this.A01;
            nmb.A07(paymentsLoggingSessionData, "cancel", "button_name");
            nmb.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_click");
        }
    }

    public void A04(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData) {
        if (paymentsLoggingSessionData != null) {
            NMB nmb = this.A01;
            nmb.A07(paymentsLoggingSessionData, "forget", "button_name");
            nmb.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_click");
        }
    }

    public void A05(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType) {
        if (paymentsLoggingSessionData != null) {
            A02(this, paymentsLoggingSessionData, paymentItemType);
            this.A01.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_api_init");
        }
    }

    public void A06(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType) {
        if (paymentsLoggingSessionData != null) {
            A02(this, paymentsLoggingSessionData, paymentItemType);
            this.A01.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_success");
        }
    }

    public void A07(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, String str) {
        if (paymentsLoggingSessionData == null || paymentItemType == null || str == null) {
            return;
        }
        NMB nmb = this.A01;
        nmb.A07(paymentsLoggingSessionData, str, "page");
        nmb.A02(null, paymentsFlowStep, paymentsLoggingSessionData, paymentItemType);
    }

    public void A08(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, Throwable th) {
        if (paymentsLoggingSessionData != null) {
            A02(this, paymentsLoggingSessionData, paymentItemType);
            NMB nmb = this.A01;
            nmb.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_fail");
            nmb.A05(paymentsFlowStep, paymentsLoggingSessionData, th);
        }
    }

    public void A09(PaymentsLoggingSessionData paymentsLoggingSessionData, String str) {
        if (paymentsLoggingSessionData != null) {
            NMB nmb = this.A01;
            nmb.A07(paymentsLoggingSessionData, str, "fingerprint_availability");
            nmb.A04(PaymentsFlowStep.A0N, paymentsLoggingSessionData, "payflows_field_focus");
        }
    }
}
