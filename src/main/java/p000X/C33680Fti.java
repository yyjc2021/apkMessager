package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fti, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33680Fti {
    public final C32802FcG A00;

    public C33680Fti(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str) {
        if (!str.equals("SectionFooters")) {
            throw C18P.A0h(str);
        }
        C32802FcG c32802FcG = new C32802FcG();
        c32802FcG.A02 = C1Y9.A02;
        c32802FcG.A05 = C1YE.A01;
        c32802FcG.A01 = fbUserSession;
        c32802FcG.A00 = context;
        c32802FcG.A03 = threadKey;
        c32802FcG.A04 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32802FcG;
    }
}
