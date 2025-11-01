package p000X;

import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;

/* renamed from: X.Ntw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49687Ntw implements InterfaceC50512OWe {

    /* renamed from: $t */
    public final int f2941$t;
    public final Object A00;
    public final Object A01;

    public C49687Ntw(Object obj, Object obj2, int i) {
        this.f2941$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC50512OWe
    public void Bt8() {
        NNb nNb;
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentsFlowStep paymentsFlowStep;
        switch (this.f2941$t) {
            case 0:
                C46332Lws c46332Lws = (C46332Lws) this.A00;
                nNb = c46332Lws.A02;
                paymentsLoggingSessionData = c46332Lws.A00;
                paymentsFlowStep = PaymentsFlowStep.A0f;
                break;
            case 1:
                C46329Lwp c46329Lwp = (C46329Lwp) this.A00;
                nNb = c46329Lwp.A02;
                paymentsLoggingSessionData = c46329Lwp.A00;
                paymentsFlowStep = PaymentsFlowStep.A0i;
                break;
            case 2:
                C46331Lwr c46331Lwr = (C46331Lwr) this.A00;
                nNb = c46331Lwr.A02;
                paymentsLoggingSessionData = c46331Lwr.A00;
                paymentsFlowStep = PaymentsFlowStep.A1f;
                break;
            default:
                C46333Lwt c46333Lwt = (C46333Lwt) this.A00;
                nNb = c46333Lwt.A03;
                paymentsLoggingSessionData = c46333Lwt.A00;
                paymentsFlowStep = PaymentsFlowStep.A1f;
                break;
        }
        nNb.A03(paymentsFlowStep, paymentsLoggingSessionData);
        ((InterfaceC50567OZc) this.A01).AGE(0, null);
    }

    @Override // p000X.InterfaceC50512OWe
    public void Cbv() {
        ((InterfaceC50567OZc) this.A01).C6h();
    }
}
