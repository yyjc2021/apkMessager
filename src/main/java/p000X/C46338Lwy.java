package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.Lwy */
/* loaded from: classes9.dex */
public final class C46338Lwy extends AbstractC46990MZl {
    public C48164Mv3 A00;
    public PaymentsLoggingSessionData A01;
    public PaymentItemType A02;
    public String A03;
    public final NNb A04;
    public final NM9 A05;
    public final NOr A06;
    public final C5LB A07;
    public final Executor A08;

    public C46338Lwy() {
        NOr nOr = (NOr) AbstractC272018e.A05(132039);
        NNb nNb = (NNb) AbstractC272018e.A05(132010);
        NM9 nm9 = (NM9) AbstractC44811L6q.A0S(131985);
        C5LB c5lb = (C5LB) AbstractC272018e.A05(49277);
        C48164Mv3 c48164Mv3 = (C48164Mv3) C272118f.A01(132021);
        Executor executorA17 = ECI.A17();
        this.A06 = nOr;
        this.A04 = nNb;
        this.A05 = nm9;
        this.A07 = c5lb;
        this.A00 = c48164Mv3;
        this.A08 = executorA17;
    }

    public static void A00(FbUserSession fbUserSession, OYj oYj, InterfaceC50567OZc interfaceC50567OZc, C46338Lwy c46338Lwy, PaymentsFlowStep paymentsFlowStep, String str) {
        c46338Lwy.A04.A06(paymentsFlowStep, c46338Lwy.A01, c46338Lwy.A02);
        c46338Lwy.A03 = str;
        oYj.D9V();
        if (NOr.A02()) {
            C48164Mv3 c48164Mv3 = c46338Lwy.A00;
            PaymentsLoggingSessionData paymentsLoggingSessionData = c46338Lwy.A01;
            C0M4 c0m4 = c48164Mv3.A01;
            if (((C46974MYt) c0m4.get()).A01()) {
                Integer numA00 = ((C46974MYt) c0m4.get()).A00(fbUserSession, (N2O) c48164Mv3.A03.get());
                NNb nNb = c48164Mv3.A05;
                nNb.A09(paymentsLoggingSessionData, AbstractC47303Mfq.A00(numA00));
                if (numA00 == C0RG.A0N) {
                    PaymentItemType paymentItemType = c46338Lwy.A02;
                    PaymentsLoggingSessionData paymentsLoggingSessionData2 = c46338Lwy.A01;
                    PaymentsFlowStep paymentsFlowStep2 = PaymentsFlowStep.A0W;
                    C2AH c2ahA02 = AbstractC44812L6r.A0i().A02(fbUserSession, str);
                    c48164Mv3.A00 = c2ahA02;
                    if (AbstractC85763z2.A02(c2ahA02)) {
                        c48164Mv3.A00.cancel(true);
                    }
                    nNb.A05(PaymentsFlowStep.A0V, paymentsLoggingSessionData2, paymentItemType);
                    ListenableFuture listenableFuture = c48164Mv3.A00;
                    C1E6.A0C(c48164Mv3.A04, new C49937O4w(7, interfaceC50567OZc, paymentsLoggingSessionData2, paymentItemType, paymentsFlowStep2, c48164Mv3, oYj), listenableFuture);
                    return;
                }
            } else {
                c48164Mv3.A05.A09(paymentsLoggingSessionData, "Not Supported");
            }
        }
        interfaceC50567OZc.AGE(-1, c46338Lwy.A03);
    }
}
