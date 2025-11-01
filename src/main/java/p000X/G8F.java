package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class G8F {
    public final C273418w A00 = ECG.A0K();

    public final boolean A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, C33901cz c33901cz) {
        Class cls;
        AbstractC93764aE.A13(context, fbUserSession, threadKey);
        C24750yX.A0G(c33901cz, 4);
        C40321pS c40321pS = (C40321pS) AbstractC272018e.A07(context, 16689);
        if (threadSummary != null) {
            if (C2P5.A0G(threadSummary) || ECF.A1b(threadSummary)) {
                Boolean bool = (Boolean) c33901cz.A02("is_muted", null);
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }
            if (C2TH.A04(threadSummary)) {
                return c40321pS.A0D(threadSummary);
            }
        }
        boolean zA1L = threadKey.A1L();
        String strA00 = AbstractC44809L6o.A00(451);
        if ((zA1L || threadKey.A1P()) && C18N.A1X(C273418w.A09(this.A00), 36315559100491626L)) {
            cls = null;
            Boolean bool2 = (Boolean) c33901cz.A02("is_muted", null);
            if (bool2 == null || !bool2.booleanValue()) {
                return false;
            }
        } else {
            cls = null;
            Boolean bool3 = (Boolean) c33901cz.A02("is_muted", null);
            if (bool3 != null && bool3.booleanValue()) {
                return true;
            }
        }
        Boolean bool4 = (Boolean) c33901cz.A02(strA00, cls);
        return bool4 != null && bool4.booleanValue();
    }
}
