package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fk0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33104Fk0 {
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        ThreadKey threadKey;
        AbstractC93764aE.A0j(0, context, capabilities, fbUserSession);
        C273418w c273418wA01 = C273318u.A01(context, 100163);
        boolean zA1W = C18O.A1W(((AnonymousClass497) C272118f.A01(65648)).Aa9(), C0RG.A01);
        boolean zA17 = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? false : threadKey.A17();
        if (zA1W) {
            return capabilities.A00(66);
        }
        if (zA17) {
            C273418w c273418wA00 = C273518x.A00(83061);
            if (capabilities.A00(66) && threadSummary != null) {
                if (((C27618Cyj) C273418w.A0D(c273418wA00)).A02(fbUserSession, threadSummary.A06)) {
                    return true;
                }
            }
        } else if (threadSummary != null && !C2TH.A07(threadSummary) && !threadSummary.Aqk().A01() && ECI.A1a(c273418wA01, threadSummary)) {
            AbstractC272018e.A05(67868);
            if (!C52952Xu.A00(threadSummary)) {
                return true;
            }
        }
        return false;
    }
}
