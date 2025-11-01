package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5O4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5O4 extends AnonymousClass794 {
    public C134066Rf A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final Map A03;
    public final boolean A04;
    public final FbUserSession A05;

    public C5O4(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadKey, 2);
        this.A05 = fbUserSession;
        this.A02 = threadKey;
        this.A01 = C273518x.A00(65608);
        this.A03 = new HashMap();
        this.A04 = z;
    }

    @NeverInline
    public static final void A00(C5O4 c5o4) {
        ImmutableMap.Builder builderBuilderWithExpectedSize;
        Map map = c5o4.A03;
        synchronized (map) {
            builderBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(map.size());
            builderBuilderWithExpectedSize.putAll(map);
        }
        ImmutableMap immutableMapBuild = builderBuilderWithExpectedSize.build();
        C24750yX.A0C(immutableMapBuild);
        c5o4.A09(immutableMapBuild);
    }
}
