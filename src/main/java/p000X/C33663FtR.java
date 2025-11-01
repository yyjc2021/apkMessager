package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33663FtR {
    public final C32790Fbt A00;

    public C33663FtR(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32790Fbt c32790Fbt = new C32790Fbt();
        c32790Fbt.A02 = C1Y9.A02;
        c32790Fbt.A05 = C1YE.A01;
        c32790Fbt.A01 = fbUserSession;
        c32790Fbt.A00 = context;
        c32790Fbt.A04 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32790Fbt;
    }
}
