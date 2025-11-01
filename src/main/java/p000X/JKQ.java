package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKQ {
    public final JUM A00;

    public JKQ(Context context, FbUserSession fbUserSession, AnonymousClass636 anonymousClass636, String str, List list) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        JUM jum = new JUM();
        jum.A03 = C1Y9.A02;
        jum.A00 = -1;
        jum.A05 = C1YE.A01;
        jum.A01 = context;
        jum.A02 = fbUserSession;
        jum.A07 = list;
        jum.A06 = anonymousClass636;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = jum;
    }
}
