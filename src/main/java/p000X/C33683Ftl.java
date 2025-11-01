package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33683Ftl {
    public final G5B A00;

    public C33683Ftl(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        G5B g5b = new G5B();
        g5b.A02 = C1Y9.A02;
        g5b.A05 = C1YE.A01;
        g5b.A01 = fbUserSession;
        g5b.A00 = context;
        g5b.A04 = threadSummary;
        g5b.A06 = user;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = g5b;
    }
}
