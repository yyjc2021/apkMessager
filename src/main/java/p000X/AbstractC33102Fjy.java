package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.Fjy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33102Fjy {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        ThreadKey threadKey;
        long j;
        C24750yX.A0J(capabilities, fbUserSession);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!capabilities.A00(MinidumpReader.MODULE_FULL_SIZE) || C2TH.A07(threadSummary)) {
            return false;
        }
        if (ThreadKey.A0a(ECI.A0O(threadSummary))) {
            if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
                return false;
            }
            if (!((C52712Wn) C1C7.A05(fbUserSession, 67855)).A00(21, threadKey.A0w())) {
                return false;
            }
            HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
            C24750yX.A0C(heterogeneousMapB06);
            if (AbstractC68783Db.A00(heterogeneousMapB06)) {
                return false;
            }
            j = 36316250590227425L;
        } else {
            if (threadSummary == null) {
                return false;
            }
            j = 36316250590161888L;
        }
        return C18N.A1X(interfaceC90164IoA08, j);
    }
}
