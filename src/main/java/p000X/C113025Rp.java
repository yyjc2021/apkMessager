package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Rp */
/* loaded from: classes4.dex */
public final class C113025Rp {
    public static C113035Rq A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1J(context, fbUserSession);
        C113035Rq c113035Rq = new C113035Rq();
        c113035Rq.A00 = context;
        c113035Rq.A07 = threadKey;
        c113035Rq.A02 = fbUserSession;
        c113035Rq.A01 = context;
        c113035Rq.A04 = C27791Ba.A00(context, 65619);
        c113035Rq.A06 = C273318u.A01(context, 99300);
        c113035Rq.A05 = C273518x.A00(67682);
        c113035Rq.A03 = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(c113035Rq.A04)), new C187628sF(c113035Rq, 4), "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c113035Rq;
    }
}
