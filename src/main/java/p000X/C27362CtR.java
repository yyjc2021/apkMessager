package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.CtR */
/* loaded from: classes6.dex */
public final class C27362CtR {
    public Context A00;
    public FbUserSession A01;
    public C4EB A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ConcurrentHashMap A07;
    public C0K4 A08;
    public C4D0 A09;

    public static final void A00(C27362CtR c27362CtR, ThreadKey threadKey) {
        C0WC c0wc;
        Object value;
        BVL bvl;
        BTS bts = (BTS) c27362CtR.A07.get(threadKey);
        if (bts == null || (c0wc = (C0WC) bts.A01) == null) {
            return;
        }
        ThreadSummary threadSummaryBJ9 = ((InterfaceC90534Kk) C273418w.A0D(c27362CtR.A05)).BJ9(threadKey);
        if (threadSummaryBJ9 == null) {
            C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(c27362CtR.A04)).A02(threadKey);
            c113085RyA02.A02 = true;
            c113085RyA02.A03(new C28101DLv(c0wc, 2));
        } else {
            do {
                value = c0wc.getValue();
                bvl = new BVL();
                bvl.A00 = threadSummaryBJ9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } while (!c0wc.AH4(value, bvl));
        }
    }
}
