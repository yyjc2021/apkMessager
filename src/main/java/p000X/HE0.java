package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;

/* loaded from: classes7.dex */
public final class HE0 implements Runnable {
    public static final String __redex_internal_original_name = "ArmadilloThreadSendAttemptLoggerPluginSpec$logMessageSendRequest$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ String A02;

    public HE0(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        this.A01 = threadKey;
        this.A00 = fbUserSession;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadKey threadKey = this.A01;
        long j = threadKey.A11() ? 16L : 15L;
        FbUserSession fbUserSession = this.A00;
        C33834Fwa c33834Fwa = (C33834Fwa) AbstractC29061Hl.A06(fbUserSession, 100119);
        C112715Pz c112715Pz = (C112715Pz) AbstractC29061Hl.A06(fbUserSession, 66406);
        long jA0x = threadKey.A0x();
        Map map = c33834Fwa.A00;
        if (map.get(Long.valueOf(jA0x)) == null) {
            c112715Pz.A00(new GxF(fbUserSession, c33834Fwa, threadKey, this.A02, 3, j), threadKey.A0x());
            return;
        }
        Object obj = map.get(AbstractC22356AkH.A0k(threadKey));
        if (obj == null) {
            obj = null;
        }
        AbstractC33199Fla.A00((Long) obj, this.A02, j);
    }
}
