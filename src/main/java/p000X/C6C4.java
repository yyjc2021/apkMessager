package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.6C4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6C4 implements HOV {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C6C4(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    public ImmutableMap A00(Map map) {
        String str;
        Integer num;
        C24750yX.A0G(map, 0);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        for (Map.Entry entry : map.entrySet()) {
            UserKey userKey = (UserKey) entry.getKey();
            C56K c56k = (C56K) entry.getValue();
            ThreadKey threadKey = this.A01;
            ThreadKey threadKeyA0A = threadKey;
            boolean zA13 = threadKey.A13();
            if (zA13) {
                threadKeyA0A = ThreadKey.A0N(threadKey.A02, threadKey.A05);
            } else if (threadKey.A14()) {
                threadKeyA0A = ThreadKey.A0A(threadKey.A04);
            }
            if (c56k.A00(threadKeyA0A)) {
                int iIntValue = -1;
                if (zA13) {
                    str = userKey.f3830id;
                    C7TK c7tk = (C7TK) c56k.A05.get(ThreadKey.A0N(threadKey.A02, threadKey.A05));
                    if (c7tk != null && (num = c7tk.A02) != null) {
                        iIntValue = num.intValue();
                    }
                } else {
                    str = userKey.f3830id;
                }
                builder.put(str, Integer.valueOf(iIntValue));
            }
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        return A00((Map) obj);
    }
}
