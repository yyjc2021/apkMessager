package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GFP {
    public static C34179GBa A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n, User user) {
        AbstractC22363AkO.A1U(fbUserSession, context, c0x0, interfaceC30127E9n);
        C24750yX.A0G(threadKey, 5);
        C34179GBa c34179GBa = new C34179GBa();
        c34179GBa.A02 = fbUserSession;
        c34179GBa.A00 = context;
        c34179GBa.A01 = c0x0;
        c34179GBa.A0A = interfaceC30127E9n;
        c34179GBa.A08 = threadKey;
        c34179GBa.A0B = user;
        c34179GBa.A09 = threadSummary;
        c34179GBa.A04 = ECG.A0K();
        c34179GBa.A06 = C273318u.A01(context, 16689);
        c34179GBa.A05 = C273318u.A01(context, 66318);
        c34179GBa.A03 = C273318u.A01(context, 100647);
        c34179GBa.A07 = AbstractC29061Hl.A02(fbUserSession, 81932);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34179GBa;
    }
}
