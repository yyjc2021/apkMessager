package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Psk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52749Psk {
    public FbUserSession A00;
    public HashMap A01;

    public final void A00(ThreadKey threadKey, Integer num) {
        C24750yX.A0G(num, 1);
        QF6 qf6 = (QF6) this.A01.get(Long.valueOf(threadKey.A04));
        if (qf6 != null) {
            AnonymousClass620 anonymousClass620 = qf6.A00;
            C7e0 c7e0 = new C7e0();
            c7e0.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass289 anonymousClass289 = AnonymousClass620.A03;
            anonymousClass620.A09(c7e0);
        }
    }
}
