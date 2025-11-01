package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public abstract class GFI {
    public static final C114015Wm A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, MigColorScheme migColorScheme) {
        AbstractC93764aE.A13(context, fbUserSession, c0x0);
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(threadKey, 4);
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ(context.getResources().getString(2132024542));
        c141436jZ.A06 = migColorScheme;
        c141436jZ.A00 = c45761zkA0K.A04(EnumC34131dQ.A2l);
        c141436jZ.A04 = new GwE(1, migColorScheme, threadKey, fbUserSession, context, c0x0, threadSummary);
        return new C114015Wm(c141436jZ);
    }

    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        if (threadSummary != null) {
            C272118f.A01(67424);
            C32958Fg0 c32958Fg0 = (C32958Fg0) C273318u.A05(context, 100072);
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0F(threadKey);
            c32958Fg0.A01(c0x0, fbUserSession, threadKey, threadSummary, EnumC113315Th.A0N);
        }
    }
}
