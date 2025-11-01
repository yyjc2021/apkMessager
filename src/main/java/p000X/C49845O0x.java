package p000X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.O0x */
/* loaded from: classes9.dex */
public final class C49845O0x implements InterfaceC44354KvH {

    /* renamed from: $t */
    public final int f2971$t;
    public final Object A00;

    public C49845O0x(Object obj, int i) {
        this.f2971$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44354KvH
    public void C38(C58462jc c58462jc) {
        switch (this.f2971$t) {
            case 0:
                LTU ltu = (LTU) this.A00;
                NNb nNb = ltu.A0D;
                PaymentPinParams paymentPinParams = ltu.A0E;
                PaymentsLoggingSessionData paymentsLoggingSessionData = paymentPinParams.A09;
                PaymentsFlowStep paymentsFlowStepA00 = NNb.A00(paymentPinParams.A06);
                if (paymentsLoggingSessionData != null) {
                    NMB nmb = nNb.A01;
                    nmb.A07(paymentsLoggingSessionData, "pin_nux_learn_more", "button_name");
                    nmb.A04(paymentsFlowStepA00, paymentsLoggingSessionData, "payflows_click");
                }
                String strA0o = c58462jc.A0o();
                if (strA0o != null) {
                    AbstractC44811L6q.A0t(AbstractC93734aB.A0C().setData(AbstractC44815L6u.A08(ltu.A0X, strA0o)), ltu, AbstractC36435HSq.A10(ltu.A0Y).A02());
                    break;
                }
                break;
            case 1:
                if (c58462jc != null) {
                    String strA0o2 = c58462jc.A0o();
                    if (!TextUtils.isEmpty(strA0o2)) {
                        LTH lth = (LTH) this.A00;
                        if (lth.getContext() != null) {
                            ImmutableList immutableList = LTH.A0t;
                            ((MXO) lth.A0l.get()).A00(CardFormParams.A00(lth).cardFormAnalyticsParams.paymentsLoggingSessionData.sessionId).A06(strA0o2, CardFormParams.A00(lth).paymentItemType.mValue);
                            AbstractC10200Or.A02(lth.getContext(), AbstractC93734aB.A0C().setData(C0C4.A04(strA0o2)));
                            break;
                        }
                    }
                }
                break;
            case 2:
                ((OU9) this.A00).C38(c58462jc);
                break;
            default:
                try {
                    Intent intentAddFlags = AbstractC93734aB.A0C().addFlags(268435456);
                    String strA0o3 = c58462jc.A0o();
                    C06D.A02(strA0o3);
                    AbstractC10200Or.A0B(((C48653NEr) this.A00).A00, intentAddFlags.setData(C0C4.A04(strA0o3)));
                    break;
                } catch (IllegalArgumentException | SecurityException e) {
                    C18960nH.A0H("DisabledPaymentMethodHelper", "Failed to parse Learn more link", e);
                    return;
                }
        }
    }
}
