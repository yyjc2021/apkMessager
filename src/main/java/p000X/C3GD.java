package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.3GD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3GD {
    public final C3C0 A00;

    public C3GD(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C3C0 c3c0 = new C3C0();
        c3c0.A02 = C1Y9.A02;
        c3c0.A05 = C1YE.A01;
        c3c0.A01 = fbUserSession;
        c3c0.A00 = context;
        c3c0.A04 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3c0;
    }
}
