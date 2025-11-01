package p000X;

import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import java.util.concurrent.Executor;

/* renamed from: X.Nts, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49683Nts implements OU8 {
    public final /* synthetic */ InterfaceC50579Oau A00;
    public final /* synthetic */ InterfaceC50567OZc A01;
    public final /* synthetic */ C46336Lww A02;

    public C49683Nts(InterfaceC50579Oau interfaceC50579Oau, InterfaceC50567OZc interfaceC50567OZc, C46336Lww c46336Lww) {
        this.A02 = c46336Lww;
        this.A01 = interfaceC50567OZc;
        this.A00 = interfaceC50579Oau;
    }

    @Override // p000X.OU8
    public void CJI(String str) {
        C46336Lww c46336Lww = this.A02;
        InterfaceC50567OZc interfaceC50567OZc = this.A01;
        InterfaceC50579Oau interfaceC50579Oau = this.A00;
        c46336Lww.A09.A05(PaymentsFlowStep.A2b, c46336Lww.A00, c46336Lww.A01);
        interfaceC50579Oau.DAR();
        C5LB c5lbA0b = AbstractC36439HSu.A0b(c46336Lww.A07);
        Executor executorA14 = C18N.A14(c46336Lww.A08);
        NM9 nm9 = (NM9) c46336Lww.A06.get();
        String strA00 = InterfaceC50567OZc.A00(interfaceC50567OZc);
        PaymentsLoggingSessionData paymentsLoggingSessionData = c46336Lww.A00;
        c5lbA0b.A05(new C45194LWp(interfaceC50567OZc, interfaceC50579Oau, c46336Lww, str, 3), nm9.A06(str, strA00, paymentsLoggingSessionData != null ? paymentsLoggingSessionData.sessionId : null), "VERIFY_PASSWORD_API_REQUEST", executorA14);
    }
}
