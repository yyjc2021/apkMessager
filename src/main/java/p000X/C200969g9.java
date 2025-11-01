package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.data.repository.sharedmedia.ThreadKeyAndMedia;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9g9 */
/* loaded from: classes5.dex */
public final class C200969g9 {
    public FbUserSession A00;
    public Map A01;

    public final C197169Qk A00(ThreadKeyAndMedia threadKeyAndMedia) {
        AbstractC272018e.A05(69388);
        C22G c22g = (C22G) C272118f.A01(67682);
        Context contextA00 = FbInjector.A00();
        FbUserSession fbUserSession = this.A00;
        C18Q.A0W(contextA00, fbUserSession, c22g);
        C197169Qk c197169Qk = new C197169Qk();
        ((AbstractC23113AxP) c197169Qk).A00 = c22g;
        ((AbstractC23113AxP) c197169Qk).A01 = threadKeyAndMedia;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197169Qk.A00 = contextA00;
        c197169Qk.A02 = C273318u.A01(contextA00, 83165);
        c197169Qk.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map = this.A01;
        C24750yX.A0B(map);
        map.put(threadKeyAndMedia, c197169Qk);
        return c197169Qk;
    }
}
