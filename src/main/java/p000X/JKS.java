package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKS {
    public final J6M A00;

    public JKS(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC875945w interfaceC875945w, HeterogeneousMap heterogeneousMap, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        J6M j6m = new J6M();
        j6m.A02 = C1Y9.A02;
        j6m.A05 = C1YE.A01;
        j6m.A00 = context;
        j6m.A04 = threadKey;
        j6m.A01 = fbUserSession;
        j6m.A07 = heterogeneousMap;
        j6m.A06 = interfaceC875945w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = j6m;
    }
}
