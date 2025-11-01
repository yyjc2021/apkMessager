package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.D0l */
/* loaded from: classes6.dex */
public abstract class AbstractC27701D0l {
    public static final C114015Wm A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, MigColorScheme migColorScheme) {
        C24750yX.A0I(fbUserSession, context);
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(threadKey, 3);
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ(context.getResources().getString(2132024417));
        c141436jZ.A06 = migColorScheme;
        AbstractC22353AkE.A1E(EnumC34131dQ.A6j, c45761zkA0K, c141436jZ);
        return AbstractC22354AkF.A0m(new DSB(1, context, fbUserSession, threadKey, threadSummary), c141436jZ);
    }

    public static final void A01(Context context, View view, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        JoinableInfo joinableInfo;
        if (threadSummary != null) {
            C272118f.A01(68126);
            C22369AkV.A00.A0C(CO7.A0W, null);
            GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
            String strValueOf = String.valueOf((groupThreadDataAqk == null || (joinableInfo = groupThreadDataAqk.A06) == null) ? null : joinableInfo.A00);
            if (strValueOf == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C2TH.A0A(threadSummary)) {
                GSl.A04(context, strValueOf);
                return;
            }
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            GSl.A02(context, view, fbUserSession, FLX.A05, threadKey, "thread_details", strValueOf);
        }
    }
}
