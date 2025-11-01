package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C205299od {
    public final C1918792e A00;

    public C205299od(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C1918792e c1918792e = new C1918792e();
        c1918792e.A03 = C1Y9.A02;
        c1918792e.A00 = -1;
        c1918792e.A04 = C1YE.A01;
        c1918792e.A01 = context;
        c1918792e.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c1918792e;
    }
}
