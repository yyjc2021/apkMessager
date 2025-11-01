package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKP {
    public final J5U A00;

    public JKP(Context context, FbUserSession fbUserSession, String str, List list) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        J5U j5u = new J5U();
        j5u.A02 = C1Y9.A02;
        j5u.A03 = C1YE.A01;
        j5u.A00 = context;
        j5u.A04 = list;
        j5u.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = j5u;
    }
}
