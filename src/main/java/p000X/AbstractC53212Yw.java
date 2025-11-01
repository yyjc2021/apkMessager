package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.2Yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53212Yw {
    public static final C273418w A00;
    public static final C273418w A01;
    public static final C273418w A02;
    public static final C273418w A03;
    public static final C273418w A04;

    static {
        C273418w c273418wA00 = C273518x.A00(67424);
        A03 = c273418wA00;
        A04 = C273318u.A00(98344);
        A02 = C273518x.A00(68618);
        A00 = C273518x.A00(67762);
        A01 = C273518x.A00(82551);
        c273418wA00.A00.get();
    }

    public static final boolean A00(ThreadSummary threadSummary) {
        Capabilities capabilities;
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A17()) {
            return !C1289065j.A01(Long.valueOf(threadKey.A04), threadSummary.A06) && (capabilities = threadSummary.A13) != null && capabilities.A00(253) && C18N.A1X(C22937Au9.A01((C22937Au9) C273418w.A0D(A01)), 36314786018763590L);
        }
        return false;
    }

    public static final boolean A01(ThreadSummary threadSummary) {
        Capabilities capabilities;
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A17()) {
            return C1289065j.A01(Long.valueOf(threadKey.A04), threadSummary.A06) && (capabilities = threadSummary.A13) != null && capabilities.A00(253);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(ThreadSummary threadSummary) {
        if (!C2TH.A07(threadSummary)) {
            return false;
        }
        Capabilities capabilities = threadSummary.A13;
        if (capabilities == null || !capabilities.A00(223)) {
            ImmutableList immutableList = threadSummary.A1B;
            C24750yX.A0C(immutableList);
            if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
                return false;
            }
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                if (threadParticipant.A00() != C2MG.A04) {
                    UserKey userKey = threadParticipant.A05.A0G;
                    if (C24750yX.areEqual(userKey != null ? userKey.f3830id : null, threadSummary.A1r)) {
                        if (!C18N.A1V(C1DO.A09, C273418w.A08(A02), 2342162000000596811L)) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        if (!C18N.A1V(C1DO.A09, C273418w.A08(A02), 36318990785657663L)) {
        }
        EnumC28011By enumC28011By = threadSummary.A0c;
        return enumC28011By != null && enumC28011By == EnumC28011By.A0M;
    }
}
