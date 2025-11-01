package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.9zW */
/* loaded from: classes5.dex */
public final class C210219zW {
    public static C200539es A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C200539es c200539es = new C200539es();
        c200539es.A00 = context;
        c200539es.A01 = fbUserSession;
        c200539es.A03 = threadKey;
        c200539es.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66234);
        c200539es.A04 = AbstractC81153pm.A00(new C187658sI(c200539es, 24), new C36872Heh(c200539es, 8));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c200539es;
    }
}
