package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gk5, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35073Gk5 implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f1851$t;
    public final Object A00;

    public C35073Gk5(Object obj, int i) {
        this.f1851$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        if (this.f1851$t == 0) {
            InterfaceC36339HOo interfaceC36339HOo = (InterfaceC36339HOo) this.A00;
            if (threadSummary != null) {
                interfaceC36339HOo.CCp(threadSummary);
                return;
            } else {
                interfaceC36339HOo.CCQ();
                return;
            }
        }
        EWI ewi = (EWI) this.A00;
        ewi.A0C = threadSummary;
        if (threadSummary != null) {
            if (ECJ.A1T(ewi)) {
                EWI.A05(ewi);
                return;
            }
            C32901FeO c32901FeO = (C32901FeO) ewi.A0Q.get();
            FbUserSession fbUserSession = ewi.A01;
            AnonymousClass066.A00(fbUserSession);
            c32901FeO.A00(fbUserSession, EWI.A01(ewi.A0C.Aqk().A06.A02.A00));
        }
    }
}
