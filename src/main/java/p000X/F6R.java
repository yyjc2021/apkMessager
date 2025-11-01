package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashSet;

/* loaded from: classes7.dex */
public final class F6R extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public GQV A02;

    public static ThreadSummary A00(FbUserSession fbUserSession, ThreadSummary threadSummary, F6R f6r, C34199GCc c34199GCc) {
        H23 h23 = (H23) C32393FEv.A00((C32393FEv) c34199GCc.A02, 58);
        if (threadSummary == null || h23.isPinned == null) {
            return threadSummary;
        }
        C100654n3 c100654n3 = (C100654n3) C1C7.A04(fbUserSession, 49382);
        boolean zBooleanValue = h23.isPinned.booleanValue();
        long jA0A = AbstractC93754aD.A0A(h23.timestamp);
        long jA0D = C18P.A0D(f6r.A01);
        C2MQ c2mqA0n = ECF.A0n(threadSummary);
        c2mqA0n.A2X = zBooleanValue;
        if (!zBooleanValue) {
            jA0A = 0;
        }
        c2mqA0n.A0M = jA0A;
        ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
        C100654n3.A0E(c100654n3, threadSummaryA0q);
        return AbstractC35722Gzq.A0K(c100654n3, threadSummaryA0q, threadSummary, jA0D);
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o;
        if (bundle.containsKey("pinned_status_thread_summary")) {
            threadSummaryA0o = ECF.A0o(bundle, "pinned_status_thread_summary");
        } else {
            C32393FEv c32393FEv = (C32393FEv) c34199GCc.A02;
            threadSummaryA0o = ECK.A0W(this.A00).A0G(this.A02.A01(((H23) C32393FEv.A00(c32393FEv, 58)).threadKey), 0).A05;
        }
        if (threadSummaryA0o != null) {
            FbUserSession fbUserSession = this.A00;
            C101074nl c101074nl = ((C101144ns) C1C7.A04(fbUserSession, 100319)).A03;
            C101104no c101104noA05 = C101074nl.A05(c101074nl);
            try {
                ThreadKey threadKey = threadSummaryA0o.A0i;
                C101074nl.A0N(c101074nl, threadKey);
                C101134nr c101134nrA04 = C101074nl.A04(c101074nl, EnumC57382hd.A0G);
                C101134nr c101134nrA042 = C101074nl.A04(c101074nl, EnumC57382hd.A07);
                if (threadSummaryA0o.A2X) {
                    c101134nrA04.A03.A01();
                    LinkedHashSet linkedHashSet = c101134nrA04.A00;
                    if (linkedHashSet != null) {
                        linkedHashSet.add(threadKey);
                    }
                    c101134nrA042.A03.A01();
                    LinkedHashSet linkedHashSet2 = c101134nrA042.A00;
                    if (linkedHashSet2 != null) {
                        linkedHashSet2.add(threadKey);
                    }
                } else {
                    c101134nrA04.A00(threadKey);
                    c101134nrA042.A00(threadKey);
                }
                C101074nl.A0K(c101074nl, threadSummaryA0o.A0c, threadSummaryA0o.A0g, threadSummaryA0o);
                if (c101104noA05 != null) {
                    c101104noA05.close();
                }
                C34589Gc0.A00(threadKey, ECK.A0c(fbUserSession));
            } catch (Throwable th) {
                if (c101104noA05 != null) {
                    try {
                        c101104noA05.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    }
}
