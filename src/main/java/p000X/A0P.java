package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class A0P {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(A0P a0p, ThreadSummary threadSummary, String str) {
        if (threadSummary != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(a0p.A00), C18M.A00(1528));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("action", str);
                ThreadKey threadKey = threadSummary.A0i;
                AbstractC165637oT.A19(c62112rgA0A, threadKey);
                AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
                c62112rgA0A.A6X(AbstractC44809L6o.A00(537), Long.valueOf(threadKey.A02));
                ImmutableList immutableList = threadSummary.A1B;
                C24750yX.A0C(immutableList);
                int i = 0;
                if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                    Iterator<E> it = immutableList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                        C24750yX.A0F(threadParticipant);
                        if (C2NN.A03(threadParticipant)) {
                            i = 1;
                            break;
                        }
                    }
                }
                C62112rg.A07(c62112rgA0A, AbstractC44809L6o.A00(538), i ^ 1);
                c62112rgA0A.Beo();
            }
        }
    }
}
