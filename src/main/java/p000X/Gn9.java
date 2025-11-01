package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gn9 implements HND {
    public final /* synthetic */ C32162F3a A00;

    public Gn9(C32162F3a c32162F3a) {
        this.A00 = c32162F3a;
    }

    @Override // p000X.HND
    public final void Bwk(Long l) {
        if (l != null) {
            C32162F3a c32162F3a = this.A00;
            FbUserSession fbUserSession = c32162F3a.A00;
            ThreadSummary threadSummary = c32162F3a.A02;
            String str = c32162F3a.A08;
            C41331rM c41331rM = c32162F3a.A03;
            C33895Fxk c33895Fxk = c32162F3a.A05;
            AbstractC22363AkO.A1U(fbUserSession, threadSummary, str, c41331rM);
            C32163F3b c32163F3b = new C32163F3b();
            ((F3Z) c32163F3b).A00 = null;
            ((F3Z) c32163F3b).A03 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c32163F3b.A00 = fbUserSession;
            c32163F3b.A01 = threadSummary;
            c32163F3b.A06 = str;
            c32163F3b.A02 = c41331rM;
            c32163F3b.A05 = l;
            c32163F3b.A03 = c33895Fxk;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c32162F3a.A06 = c32163F3b;
            c32163F3b.A01();
        }
    }
}
