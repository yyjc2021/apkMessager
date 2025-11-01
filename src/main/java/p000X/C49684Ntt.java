package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ntt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49684Ntt implements OU8 {

    /* renamed from: $t */
    public final int f2938$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C49684Ntt(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2938$t = i;
        this.A00 = obj4;
        this.A01 = obj;
        this.A02 = obj3;
        this.A03 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OU8
    public void CJI(String str) {
        FbUserSession fbUserSession;
        InterfaceC50567OZc interfaceC50567OZc;
        Object obj;
        NG5 ng5;
        long jB5f;
        int i;
        C46328Lwo c46328Lwo;
        switch (this.f2938$t) {
            case 0:
                C46328Lwo c46328Lwo2 = (C46328Lwo) this.A00;
                fbUserSession = (FbUserSession) this.A01;
                interfaceC50567OZc = (InterfaceC50567OZc) this.A02;
                obj = this.A03;
                ng5 = c46328Lwo2.A03;
                jB5f = interfaceC50567OZc.B5f();
                i = 0;
                c46328Lwo = c46328Lwo2;
                break;
            case 1:
                C46330Lwq c46330Lwq = (C46330Lwq) this.A00;
                fbUserSession = (FbUserSession) this.A01;
                interfaceC50567OZc = (InterfaceC50567OZc) this.A02;
                obj = this.A03;
                ng5 = c46330Lwq.A03;
                jB5f = interfaceC50567OZc.B5f();
                i = 1;
                c46328Lwo = c46330Lwq;
                break;
            default:
                C46337Lwx c46337Lwx = (C46337Lwx) this.A00;
                InterfaceC50567OZc interfaceC50567OZc2 = (InterfaceC50567OZc) this.A02;
                InterfaceC50579Oau interfaceC50579Oau = (InterfaceC50579Oau) this.A03;
                c46337Lwx.A09.A05(PaymentsFlowStep.A2b, c46337Lwx.A01, c46337Lwx.A02);
                interfaceC50579Oau.DAR();
                C5LB c5lbA0b = AbstractC36439HSu.A0b(c46337Lwx.A07);
                Executor executorA14 = C18N.A14(c46337Lwx.A08);
                NM9 nm9 = (NM9) c46337Lwx.A06.get();
                String strA00 = InterfaceC50567OZc.A00(interfaceC50567OZc2);
                PaymentsLoggingSessionData paymentsLoggingSessionData = c46337Lwx.A01;
                c5lbA0b.A05(new C45194LWp(interfaceC50567OZc2, interfaceC50579Oau, c46337Lwx, str, 4), nm9.A06(str, strA00, paymentsLoggingSessionData != null ? paymentsLoggingSessionData.sessionId : null), "VERIFY_PASSWORD_API_REQUEST", executorA14);
                return;
        }
        C46321Lwh c46321Lwh = new C46321Lwh(i, obj, interfaceC50567OZc, c46328Lwo);
        O4O o4o = new O4O(fbUserSession, ng5, str, jB5f);
        C48074MtB c48074MtB = new C48074MtB();
        c48074MtB.A02 = "p2p_pin_deleted";
        c48074MtB.A01 = "p2p_pin_delete_fail";
        c48074MtB.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ng5.A01 = NG5.A00(c48074MtB, c46321Lwh, ng5, o4o, ng5.A01);
    }
}
