package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.CWr */
/* loaded from: classes6.dex */
public final class C26183CWr {
    public FbUserSession A00;
    public C273418w A01;
    public C46973MYs A02;

    public final void A00(C2D2 c2d2, String str) {
        C2D2 c2d2A08 = c2d2.A08();
        if (c2d2A08 != null) {
            this.A02.A00(str);
            Executor executorA0E = C273418w.A0E(this.A01);
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 1);
            RunnableC28567Dcv runnableC28567Dcv = new RunnableC28567Dcv();
            runnableC28567Dcv.A00 = fbUserSession;
            runnableC28567Dcv.A02 = str;
            runnableC28567Dcv.A01 = c2d2A08;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            executorA0E.execute(runnableC28567Dcv);
        }
    }
}
