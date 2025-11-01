package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9yp */
/* loaded from: classes5.dex */
public final class C209949yp {
    public static C176298Ky A00(Context context, FbUserSession fbUserSession, String str) {
        C18P.A1I(fbUserSession, context);
        C176298Ky c176298Ky = new C176298Ky(str);
        c176298Ky.A01 = fbUserSession;
        c176298Ky.A00 = context;
        c176298Ky.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        c176298Ky.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        c176298Ky.A04 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        c176298Ky.A05 = new C1920493h(c176298Ky, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c176298Ky;
    }
}
