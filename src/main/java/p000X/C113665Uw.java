package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.5Uw */
/* loaded from: classes4.dex */
public final class C113665Uw {
    public final C273418w A01 = C273318u.A00(68485);
    public final C273418w A03 = C273518x.A00(16436);
    public final C273418w A05 = AbstractC93754aD.A0Q(82912);
    public final C273418w A04 = AbstractC93754aD.A0Q(66826);
    public final C273418w A00 = C273518x.A00(66042);
    public final C273418w A02 = C273518x.A00(66011);
    public final ConcurrentMap A0A = new ConcurrentHashMap();
    public final ArrayList A06 = AnonymousClass001.A0t();
    public final ConcurrentMap A07 = new ConcurrentHashMap();
    public final ConcurrentMap A09 = new ConcurrentHashMap();
    public final ConcurrentMap A08 = new ConcurrentHashMap();

    public static final void A00(C113665Uw c113665Uw) {
        Iterator itA0z = C18N.A0z(c113665Uw.A06);
        while (itA0z.hasNext()) {
            C113655Uv c113655Uv = ((C113685Uy) C18N.A0o(itA0z)).A00;
            if (c113655Uv.A00) {
                FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A06(65552));
                if (!C18N.A1X(C1CO.A05(fbUserSessionA08), 72343243722991375L)) {
                    c113655Uv.A01.A02(fbUserSessionA08, c113655Uv.A02.A0A.size());
                }
            }
        }
    }

    public static final void A01(C113665Uw c113665Uw, ThreadKey threadKey) {
        ConcurrentMap concurrentMap = c113665Uw.A07;
        if (concurrentMap.containsKey(threadKey.toString())) {
            C23K c23k = (C23K) AbstractC29061Hl.A06(C273418w.A05(c113665Uw.A02), 66145);
            AbstractC63362tn abstractC63362tn = (AbstractC63362tn) concurrentMap.get(threadKey.toString());
            if (abstractC63362tn != null) {
                c23k.A01(abstractC63362tn);
            }
            concurrentMap.remove(threadKey.toString());
        }
    }

    public final void A02(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        if (threadKey != null) {
            A01(this, threadKey);
            Object objRemove = this.A0A.remove(threadKey);
            ThreadSummary threadSummaryA05 = ((C36611i3) AbstractC29061Hl.A06(C273418w.A05(this.A02), 16671)).A05(threadKey);
            if (threadSummaryA05 != null) {
                ((C4uf) AbstractC29061Hl.A06(C273418w.A05(this.A02), 49198)).A05(AbstractC104354uk.A00(threadSummaryA05.A0i), false);
            }
            if (objRemove != null) {
                A00(this);
            }
        }
    }
}
