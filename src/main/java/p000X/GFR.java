package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GFR {
    public static GBR A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        C18Q.A0W(context, c0x0, threadKey);
        C24750yX.A0G(fbUserSession, 5);
        GBR gbr = new GBR();
        gbr.A00 = context;
        gbr.A01 = c0x0;
        gbr.A07 = threadKey;
        gbr.A08 = threadSummary;
        gbr.A02 = fbUserSession;
        gbr.A04 = C273318u.A01(context, 66318);
        gbr.A05 = C273318u.A01(context, 16689);
        gbr.A03 = ECG.A0K();
        gbr.A06 = C273318u.A01(context, 68314);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gbr;
    }
}
