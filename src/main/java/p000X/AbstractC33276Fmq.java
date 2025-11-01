package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fmq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33276Fmq {
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0G(context, 0);
        AbstractC165637oT.A11(1, threadKey, capabilities, fbUserSession);
        return (!AbstractC33530Fr9.A00.A01(context, fbUserSession, threadKey, threadSummary, capabilities, true) || ((C5TU) AbstractC93734aB.A0L(fbUserSession, 68219).get()).A00() || ECI.A0X(fbUserSession).A03(threadKey)) ? false : true;
    }
}
