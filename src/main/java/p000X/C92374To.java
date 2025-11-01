package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.4To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C92374To {
    public final C4T0 A00;

    public C92374To(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C4T0 c4t0 = new C4T0();
        c4t0.A02 = C1Y9.A02;
        c4t0.A04 = C1YE.A01;
        c4t0.A01 = fbUserSession;
        c4t0.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c4t0;
    }
}
