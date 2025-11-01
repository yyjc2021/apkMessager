package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* renamed from: X.Lwi */
/* loaded from: classes9.dex */
public final class C46322Lwi extends AbstractC45223La7 {

    /* renamed from: $t */
    public final int f2772$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C46322Lwi(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f2772$t = i;
        this.A00 = obj4;
        this.A01 = obj;
        this.A02 = obj3;
        this.A03 = obj2;
        this.A04 = str;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        if (this.f2772$t != 0) {
            C46334Lwu c46334Lwu = (C46334Lwu) this.A00;
            c46334Lwu.A02.A06(PaymentsFlowStep.A0d, c46334Lwu.A00, c46334Lwu.A01);
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            Object obj2 = this.A02;
            Object obj3 = this.A03;
            String str = this.A04;
            PaymentsFlowStep paymentsFlowStep = c46334Lwu.A07.A05() ? PaymentsFlowStep.A1l : PaymentsFlowStep.A0U;
            NG5 ng5 = c46334Lwu.A05;
            ng5.A00 = NG5.A00(C48074MtB.A03, new C46322Lwi(obj2, obj3, paymentsFlowStep, c46334Lwu, str, 0), ng5, new O4L(fbUserSession, ng5, str), ng5.A00);
            return;
        }
        OperationResult operationResult = (OperationResult) obj;
        if (!operationResult.success) {
            A05(new ServiceException(operationResult));
            return;
        }
        C46334Lwu c46334Lwu2 = (C46334Lwu) this.A00;
        c46334Lwu2.A02.A06((PaymentsFlowStep) this.A02, c46334Lwu2.A00, c46334Lwu2.A01);
        if (!AbstractC29281Ij.A0A(operationResult.resultDataString)) {
            c46334Lwu2.A04.A00(operationResult.resultDataString);
        }
        InterfaceC50567OZc interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
        OYj oYj = (OYj) this.A03;
        String str2 = this.A04;
        interfaceC50567OZc.DFH(2132030202);
        interfaceC50567OZc.BhT();
        oYj.BSY();
        interfaceC50567OZc.AGE(-1, str2);
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        Object obj;
        int i = this.f2772$t;
        C46334Lwu c46334Lwu = (C46334Lwu) this.A00;
        NNb nNb = c46334Lwu.A02;
        PaymentsLoggingSessionData paymentsLoggingSessionData = c46334Lwu.A00;
        PaymentItemType paymentItemType = c46334Lwu.A01;
        if (i != 0) {
            nNb.A08(PaymentsFlowStep.A0d, paymentsLoggingSessionData, paymentItemType, serviceException);
            C18960nH.A0H("ChangePinActionController", "Failed to disable nonce", serviceException);
            obj = this.A02;
        } else {
            nNb.A08((PaymentsFlowStep) this.A02, paymentsLoggingSessionData, paymentItemType, serviceException);
            C18960nH.A0H("ChangePinActionController", "Failed to create nonce", serviceException);
            obj = this.A01;
        }
        InterfaceC50567OZc interfaceC50567OZc = (InterfaceC50567OZc) obj;
        OYj oYj = (OYj) this.A03;
        String str = this.A04;
        interfaceC50567OZc.DFH(2132030202);
        interfaceC50567OZc.BhT();
        oYj.BSY();
        interfaceC50567OZc.AGE(-1, str);
    }
}
