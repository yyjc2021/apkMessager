package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.T9x, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58324T9x {
    public final C58561TSp A00;

    public C58324T9x(Context context, FbUserSession fbUserSession, CJM cjm, ThreadSummary threadSummary, String str, boolean z) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C58561TSp c58561TSp = new C58561TSp();
        c58561TSp.A02 = C1Y9.A02;
        c58561TSp.A07 = C1YE.A01;
        c58561TSp.A01 = fbUserSession;
        c58561TSp.A00 = context;
        c58561TSp.A0A = z;
        c58561TSp.A06 = threadSummary;
        c58561TSp.A05 = cjm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c58561TSp;
    }
}
