package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;

/* renamed from: X.Jka, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41620Jka {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public String A03;
    public Set A04;

    public static final long A00(ThreadKey threadKey, C41620Jka c41620Jka) {
        if (threadKey == null) {
            return 0L;
        }
        C273418w.A0G(c41620Jka.A02);
        if (!threadKey.A15()) {
            return threadKey.A0w();
        }
        return 0L;
    }

    public static final boolean A01(C41620Jka c41620Jka) {
        return c41620Jka.A03.length() == 0;
    }
}
