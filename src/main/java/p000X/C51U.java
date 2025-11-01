package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.51U */
/* loaded from: classes4.dex */
public final class C51U {
    public int A00;
    public String A01;
    public boolean A02;
    public final Map A03 = new ConcurrentHashMap();

    @NeverInline
    public final void A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        if (!this.A02 || (str = this.A01) == null) {
            return;
        }
        Map map = this.A03;
        if (map.containsKey(threadKey)) {
            return;
        }
        map.put(threadKey, str);
    }
}
