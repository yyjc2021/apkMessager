package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CWE {
    public Map A00;

    public final C19 A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A05(82933);
        C22G c22g = (C22G) C272118f.A01(67682);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0J(contextA00, c22g);
        C19 c19 = new C19();
        ((AbstractC23113AxP) c19).A00 = c22g;
        ((AbstractC23113AxP) c19).A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c19.A01 = fbUserSession;
        c19.A00 = contextA00;
        c19.A02 = C273318u.A01(contextA00, 83164);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map = this.A00;
        C24750yX.A0B(map);
        map.put(threadKey, c19);
        return c19;
    }
}
