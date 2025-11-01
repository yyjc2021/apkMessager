package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7XJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7XJ {
    public final C7Rj A00;

    public C7XJ(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C7Rj c7Rj = new C7Rj();
        c7Rj.A02 = C1Y9.A02;
        c7Rj.A04 = C1YE.A01;
        c7Rj.A01 = fbUserSession;
        c7Rj.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c7Rj;
    }
}
