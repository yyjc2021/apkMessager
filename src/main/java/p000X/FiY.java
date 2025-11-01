package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.plugins.core.threadsettingsmenuitem.openfullview.OpenFullViewMenuItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class FiY {
    public static OpenFullViewMenuItem A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1J(context, fbUserSession);
        OpenFullViewMenuItem openFullViewMenuItem = new OpenFullViewMenuItem();
        openFullViewMenuItem.A00 = context;
        openFullViewMenuItem.A04 = threadSummary;
        openFullViewMenuItem.A01 = fbUserSession;
        openFullViewMenuItem.A03 = C273318u.A01(context, 66325);
        openFullViewMenuItem.A02 = AbstractC93734aB.A0a();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return openFullViewMenuItem;
    }
}
