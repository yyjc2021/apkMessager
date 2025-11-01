package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TAC {
    public final TWJ A00;

    public TAC(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30151EAl interfaceC30151EAl, InterfaceC30126E9m interfaceC30126E9m, HPU hpu, InterfaceC30127E9n interfaceC30127E9n, UserKey userKey, Capabilities capabilities, String str, String str2, long j, boolean z) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        TWJ twj = new TWJ();
        twj.A03 = C1Y9.A02;
        twj.A0I = C1YE.A01;
        twj.A02 = fbUserSession;
        twj.A01 = context;
        twj.A0F = threadKey;
        twj.A0S = userKey;
        twj.A0W = z;
        twj.A0N = interfaceC30151EAl;
        twj.A0O = interfaceC30126E9m;
        twj.A0P = hpu;
        twj.A0Q = interfaceC30127E9n;
        twj.A0V = str2;
        twj.A0G = threadSummary;
        twj.A0T = capabilities;
        twj.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = twj;
    }
}
