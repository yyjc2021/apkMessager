package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* renamed from: X.Lwh */
/* loaded from: classes9.dex */
public final class C46321Lwh extends AbstractC45223La7 {

    /* renamed from: $t */
    public final int f2771$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C46321Lwh(int i, Object obj, Object obj2, Object obj3) {
        this.f2771$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        if (this.f2771$t != 0) {
            C46330Lwq c46330Lwq = (C46330Lwq) this.A00;
            c46330Lwq.A02.A06(PaymentsFlowStep.A0f, c46330Lwq.A00, c46330Lwq.A01);
            ((InterfaceC50567OZc) this.A01).BlT();
            return;
        }
        C46328Lwo c46328Lwo = (C46328Lwo) this.A00;
        c46328Lwo.A02.A06(PaymentsFlowStep.A0g, c46328Lwo.A00, c46328Lwo.A01);
        InterfaceC50567OZc interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
        interfaceC50567OZc.DFH(2132030210);
        interfaceC50567OZc.AGE(-1, null);
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        NNb nNb;
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentItemType paymentItemType;
        PaymentsFlowStep paymentsFlowStep;
        if (this.f2771$t != 0) {
            C46330Lwq c46330Lwq = (C46330Lwq) this.A00;
            nNb = c46330Lwq.A02;
            paymentsLoggingSessionData = c46330Lwq.A00;
            paymentItemType = c46330Lwq.A01;
            paymentsFlowStep = PaymentsFlowStep.A0f;
        } else {
            C46328Lwo c46328Lwo = (C46328Lwo) this.A00;
            nNb = c46328Lwo.A02;
            paymentsLoggingSessionData = c46328Lwo.A00;
            paymentItemType = c46328Lwo.A01;
            paymentsFlowStep = PaymentsFlowStep.A0g;
        }
        nNb.A08(paymentsFlowStep, paymentsLoggingSessionData, paymentItemType, serviceException);
        InterfaceC50579Oau interfaceC50579Oau = (InterfaceC50579Oau) this.A02;
        interfaceC50579Oau.BSY();
        interfaceC50579Oau.AFo();
        if (interfaceC50579Oau.BjM(serviceException)) {
            return;
        }
        ((InterfaceC50567OZc) this.A01).DFH(2132030177);
    }
}
