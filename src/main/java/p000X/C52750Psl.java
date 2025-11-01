package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Psl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52750Psl {
    public FbUserSession A00;
    public HashMap A01;

    public final void A00(ThreadKey threadKey, String str) {
        QF7 qf7 = (QF7) this.A01.get(Long.valueOf(threadKey.A04));
        if (qf7 != null) {
            AnonymousClass621 anonymousClass621 = qf7.A00;
            C159577dz c159577dz = new C159577dz();
            c159577dz.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass289 anonymousClass289 = AnonymousClass621.A03;
            anonymousClass621.A09(c159577dz);
        }
    }
}
