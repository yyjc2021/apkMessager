package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public abstract class FiX {
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0H(context, 0, fbUserSession);
        C271918d c271918dA00 = C271918d.A00(98311);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 67037);
        C271918d c271918dA0J2 = AbstractC22352AkD.A0J(context, 100091);
        C271918d c271918dA0J3 = AbstractC22352AkD.A0J(context, 98777);
        if (threadSummary != null) {
            c271918dA00.get();
            if (((C113985Wj) C272118f.A01(100090)).A00(fbUserSession, threadSummary) || !(!C2TH.A07(threadSummary) || ((C113635Ur) c271918dA0J3.get()).A02(threadSummary) || C18N.A1X(ECG.A0e(c271918dA0J3), 36323414595817676L))) {
                return false;
            }
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey != null && threadKey.A14()) {
                return false;
            }
            if (((C48202Ak) c271918dA0J.get()).A01()) {
                if (!AbstractC40721qH.A00(context)) {
                    C34442GSc c34442GSc = (C34442GSc) c271918dA0J2.get();
                    C24750yX.A0C(threadKey);
                    if (c34442GSc.A09(threadKey)) {
                        return true;
                    }
                }
            } else if (AnonymousClass001.A1U(AbstractC272018e.A07(context, 98399))) {
                return !AbstractC31971Xk.A00(context);
            }
        }
        return false;
    }
}
