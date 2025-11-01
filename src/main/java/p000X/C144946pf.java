package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.6pf */
/* loaded from: classes4.dex */
public final class C144946pf {
    public final Map A00;
    public final FbUserSession A01;

    public C144946pf(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = new LinkedHashMap();
    }

    public final C144956pg A00(ThreadKey threadKey) {
        Map map;
        C144956pg c144956pg;
        C24750yX.A0G(threadKey, 0);
        synchronized (this) {
            map = this.A00;
            c144956pg = (C144956pg) map.get(threadKey);
        }
        if (c144956pg != null) {
            return c144956pg;
        }
        C144956pg c144956pg2 = new C144956pg(threadKey);
        map.put(threadKey, c144956pg2);
        return c144956pg2;
    }
}
