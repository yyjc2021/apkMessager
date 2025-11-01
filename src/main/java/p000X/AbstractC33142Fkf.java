package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Fkf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33142Fkf {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1L(threadKey, 1, capabilities);
        if ((threadSummary == null || !C2P5.A0G(threadSummary)) && !AbstractC93764aE.A1G()) {
            if (threadSummary != null) {
                ImmutableList immutableList = threadSummary.A1B;
                if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        if (AbstractC93734aB.A0j(it).A05.A0O) {
                            return false;
                        }
                    }
                }
            }
            if (!ECI.A0X(fbUserSession).A01(threadKey)) {
                C271918d c271918dA00 = C271918d.A00(67523);
                if (threadSummary != null && threadSummary.A0i.A15()) {
                    c271918dA00.get();
                    if (C30341Nf.A05()) {
                        return true;
                    }
                }
                C271918d c271918dA002 = C271918d.A00(98641);
                if (threadSummary != null && capabilities.A00(80) && !((AnonymousClass402) c271918dA002.get()).A01(threadSummary).contains(EnumC84593wU.A0E)) {
                    return true;
                }
            }
        }
        return false;
    }
}
