package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.4gJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96894gJ {
    public final C96904gK A00;

    public C96894gJ(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C96904gK c96904gK = new C96904gK();
        c96904gK.A02 = C1Y9.A02;
        c96904gK.A03 = C1YE.A01;
        c96904gK.A01 = fbUserSession;
        c96904gK.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c96904gK;
    }
}
