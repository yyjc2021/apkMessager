package p000X;

import com.facebook.payments.auth.AuthenticationActivity;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class NG5 {
    public ListenableFuture A00;
    public ListenableFuture A01;
    public ListenableFuture A02;
    public ListenableFuture A03;
    public final C35291fi A04;
    public final C0NH A05;
    public final NjG A06;
    public final Executor A07;

    public NG5() {
        NjG njGA0i = AbstractC44812L6r.A0i();
        C0NH c0nhA0D = C18O.A0D();
        C35291fi c35291fiA0C = AbstractC44814L6t.A0C();
        Executor executorA17 = ECH.A17();
        this.A06 = njGA0i;
        this.A05 = c0nhA0D;
        this.A04 = c35291fiA0C;
        this.A07 = executorA17;
    }

    public static ListenableFuture A00(C48074MtB c48074MtB, AbstractC45223La7 abstractC45223La7, NG5 ng5, Supplier supplier, ListenableFuture listenableFuture) {
        NNb nNb;
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentItemType paymentItemType;
        Object obj;
        NNb nNb2;
        PaymentsLoggingSessionData paymentsLoggingSessionData2;
        PaymentItemType paymentItemType2;
        PaymentsFlowStep paymentsFlowStep;
        PaymentsFlowStep paymentsFlowStep2;
        if (AbstractC85763z2.A02(listenableFuture)) {
            return listenableFuture;
        }
        if (abstractC45223La7 instanceof C46319Lwf) {
            LTX ltx = ((C46319Lwf) abstractC45223La7).A00;
            PaymentPinParams paymentPinParams = ltx.A06;
            PaymentsLoggingSessionData paymentsLoggingSessionData3 = paymentPinParams.A09;
            if (paymentsLoggingSessionData3 != null && paymentPinParams.A0A != null) {
                ltx.A0F.A04(PaymentsFlowStep.A0s, paymentsLoggingSessionData3, "payflows_api_init");
            }
            ltx.A03.setVisibility(0);
        } else {
            if (abstractC45223La7 instanceof C46322Lwi) {
                C46322Lwi c46322Lwi = (C46322Lwi) abstractC45223La7;
                int i = c46322Lwi.f2772$t;
                C46334Lwu c46334Lwu = (C46334Lwu) c46322Lwi.A00;
                nNb = c46334Lwu.A02;
                paymentsLoggingSessionData = c46334Lwu.A00;
                paymentItemType = c46334Lwu.A01;
                if (i != 0) {
                    paymentsFlowStep2 = PaymentsFlowStep.A0d;
                    nNb.A05(paymentsFlowStep2, paymentsLoggingSessionData, paymentItemType);
                } else {
                    obj = c46322Lwi.A02;
                }
            } else if (abstractC45223La7 instanceof C46321Lwh) {
                C46321Lwh c46321Lwh = (C46321Lwh) abstractC45223La7;
                if (c46321Lwh.f2771$t != 0) {
                    C46330Lwq c46330Lwq = (C46330Lwq) c46321Lwh.A00;
                    nNb2 = c46330Lwq.A02;
                    paymentsLoggingSessionData2 = c46330Lwq.A00;
                    paymentItemType2 = c46330Lwq.A01;
                    paymentsFlowStep = PaymentsFlowStep.A0f;
                } else {
                    C46328Lwo c46328Lwo = (C46328Lwo) c46321Lwh.A00;
                    nNb2 = c46328Lwo.A02;
                    paymentsLoggingSessionData2 = c46328Lwo.A00;
                    paymentItemType2 = c46328Lwo.A01;
                    paymentsFlowStep = PaymentsFlowStep.A0g;
                }
                nNb2.A05(paymentsFlowStep, paymentsLoggingSessionData2, paymentItemType2);
                ((InterfaceC50579Oau) c46321Lwh.A02).DAR();
            } else {
                C46320Lwg c46320Lwg = (C46320Lwg) abstractC45223La7;
                if (c46320Lwg.f2770$t != 0) {
                    NOm nOm = (NOm) c46320Lwg.A00;
                    nNb = nOm.A06;
                    MV9 mv9 = nOm.A07;
                    paymentsLoggingSessionData = mv9.A02;
                    paymentItemType = mv9.A03;
                } else {
                    AuthenticationActivity authenticationActivity = (AuthenticationActivity) c46320Lwg.A00;
                    nNb = authenticationActivity.A05;
                    AuthenticationParams authenticationParams = authenticationActivity.A06;
                    paymentsLoggingSessionData = authenticationParams.A03;
                    paymentItemType = authenticationParams.A04;
                }
                obj = c46320Lwg.A01;
            }
            paymentsFlowStep2 = (PaymentsFlowStep) obj;
            nNb.A05(paymentsFlowStep2, paymentsLoggingSessionData, paymentItemType);
        }
        ListenableFuture listenableFuture2 = (ListenableFuture) supplier.get();
        C1E6.A0E(new C45227LaB(c48074MtB, abstractC45223La7, ng5), listenableFuture2, ng5.A07);
        return listenableFuture2;
    }

    public void A01() {
        AbstractC44815L6u.A1S(this.A03);
        this.A03 = null;
        AbstractC44815L6u.A1S(this.A01);
        this.A01 = null;
        AbstractC44815L6u.A1S(this.A00);
        this.A00 = null;
        AbstractC44815L6u.A1S(this.A02);
        this.A02 = null;
    }

    public void A02(C48074MtB c48074MtB, boolean z) {
        C09D c09d;
        String str = z ? c48074MtB.A02 : c48074MtB.A01;
        if (str != null) {
            C35291fi c35291fi = this.A04;
            if (LNG.A00 == null) {
                synchronized (LNG.class) {
                    if (LNG.A00 == null) {
                        LNG.A00 = new LNG(c35291fi);
                    }
                }
            }
            LNG lng = LNG.A00;
            C2R7 c2r7A0H = ECF.A0H(str);
            c2r7A0H.A0E("pigeon_reserved_keyword_module", "p2p_settings");
            lng.A03(c2r7A0H);
        }
        if (z || (c09d = c48074MtB.A00) == null) {
            return;
        }
        this.A05.DBH(c09d);
    }
}
