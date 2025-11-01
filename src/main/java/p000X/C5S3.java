package p000X;

import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.5S3 */
/* loaded from: classes4.dex */
public abstract class C5S3 {
    /* JADX WARN: Removed duplicated region for block: B:22:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ThreadKey A00(C28051Cd c28051Cd) {
        C28051Cd c28051Cd2 = C1DM.A3S;
        if (c28051Cd.A03(c28051Cd2)) {
            String strA01 = c28051Cd.A01();
            C24750yX.A0C(strA01);
            if (!strA01.endsWith("muted_until2")) {
                String strA012 = c28051Cd.A01();
                C24750yX.A0C(strA012);
                if (strA012.endsWith("calls_muted_until")) {
                    String strA02 = c28051Cd.A02(c28051Cd2);
                    C24750yX.A0C(strA02);
                    Iterator it = C18O.A0w(strA02, "/", 0).iterator();
                    if (it.hasNext()) {
                        return ThreadKey.A0Q(Uri.decode(AnonymousClass001.A0h(it)), true);
                    }
                }
            }
        }
        return null;
    }

    public static final C28051Cd A01(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return C18O.A0K(C1DM.A1f, Uri.encode(threadKey.toString()));
    }

    public static final C28051Cd A02(ThreadKey threadKey) {
        return C18O.A0K(C1DM.A3S.A06(Uri.encode(threadKey.toString())), "/member_request_muted");
    }

    public static final C28051Cd A03(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return C18O.A0K(C1DM.A3S.A06(Uri.encode(threadKey.toString())), "/mentions_muted");
    }

    @NeverInline
    public static final C28051Cd A04(ThreadKey threadKey) {
        C4JC c4jcA06 = C1DM.A4f.A06("/").A06(Uri.encode(threadKey.toString()));
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C28051Cd A05(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C4JC c4jcA06 = C1DM.A3S.A06(Uri.encode(threadKey.toString())).A06("/calls_muted_until");
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C28051Cd A06(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C4JC c4jcA06 = C1DM.A3S.A06(Uri.encode(threadKey.toString())).A06("/group_settings");
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C28051Cd A07(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C4JC c4jcA06 = C1DM.A3S.A06(Uri.encode(threadKey.toString())).A06("/muted_until2");
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C28051Cd A08(String str) {
        return C18O.A0K(C1DM.A0A, str);
    }

    public static final C28051Cd A09(String str) {
        C24750yX.A0G(str, 0);
        C4JC c4jcA06 = C1DM.A2b.A06(Uri.encode(str));
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C28061Ce A0A(ThreadKey threadKey, String str) {
        C24750yX.A0G(str, 1);
        C28051Cd c28051CdA0K = C18O.A0K(C1DM.A24.A06(Uri.encode(threadKey.toString())), "/token");
        C28081Cg c28081Cg = C28061Ce.A01;
        C24750yX.A0G(c28051CdA0K, 0);
        return c28081Cg.A03(C28081Cg.A00(c28051CdA0K, c28081Cg), str);
    }

    public static final C28061Ce A0B(ThreadKey threadKey, String str) {
        C24750yX.A0G(str, 1);
        C28051Cd c28051CdA0K = C18O.A0K(C1DM.A24.A06(Uri.encode(threadKey.toString())), "/token_timestamp");
        C28081Cg c28081Cg = C28061Ce.A01;
        C24750yX.A0G(c28051CdA0K, 0);
        return c28081Cg.A03(C28081Cg.A00(c28051CdA0K, c28081Cg), str);
    }
}
