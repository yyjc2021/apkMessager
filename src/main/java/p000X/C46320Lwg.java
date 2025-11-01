package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.payments.auth.AuthenticationActivity;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.logging.PaymentsFlowStep;

/* renamed from: X.Lwg */
/* loaded from: classes9.dex */
public final class C46320Lwg extends AbstractC45223La7 {

    /* renamed from: $t */
    public final int f2770$t;
    public final Object A00;
    public final Object A01;

    public C46320Lwg(Object obj, Object obj2, int i) {
        this.f2770$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        OperationResult operationResult;
        N2O n2o;
        ServiceException serviceException;
        if (this.f2770$t != 0) {
            operationResult = (OperationResult) obj;
            if (!operationResult.success) {
                serviceException = new ServiceException(operationResult);
                A05(serviceException);
                return;
            }
            NOm nOm = (NOm) this.A00;
            NNb nNb = nOm.A06;
            MV9 mv9 = nOm.A07;
            nNb.A06((PaymentsFlowStep) this.A01, mv9.A02, mv9.A03);
            if (AbstractC29281Ij.A0A(operationResult.resultDataString)) {
                return;
            }
            n2o = nOm.A0C;
            n2o.A00(operationResult.resultDataString);
        }
        operationResult = (OperationResult) obj;
        if (!operationResult.success) {
            serviceException = new ServiceException(operationResult);
            A05(serviceException);
            return;
        }
        AuthenticationActivity authenticationActivity = (AuthenticationActivity) this.A00;
        NNb nNb2 = authenticationActivity.A05;
        AuthenticationParams authenticationParams = authenticationActivity.A06;
        nNb2.A05((PaymentsFlowStep) this.A01, authenticationParams.A03, authenticationParams.A04);
        if (AbstractC29281Ij.A0A(operationResult.resultDataString)) {
            return;
        }
        n2o = authenticationActivity.A09;
        n2o.A00(operationResult.resultDataString);
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        String str;
        if (this.f2770$t != 0) {
            NOm nOm = (NOm) this.A00;
            NNb nNb = nOm.A06;
            MV9 mv9 = nOm.A07;
            nNb.A08((PaymentsFlowStep) this.A01, mv9.A02, mv9.A03, serviceException);
            str = "AuthenticationManager";
        } else {
            AuthenticationActivity authenticationActivity = (AuthenticationActivity) this.A00;
            NNb nNb2 = authenticationActivity.A05;
            AuthenticationParams authenticationParams = authenticationActivity.A06;
            nNb2.A08((PaymentsFlowStep) this.A01, authenticationParams.A03, authenticationParams.A04, serviceException);
            str = "AuthenticationActivity";
        }
        C18960nH.A0H(str, "Failed to create nonce", serviceException);
    }
}
