package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0w */
/* loaded from: classes6.dex */
public final class C27711D0w {
    public static C5Z A00(Context context, FbUserSession fbUserSession, String str) {
        C18P.A1I(fbUserSession, context);
        C5Z c5z = new C5Z(str);
        c5z.A01 = fbUserSession;
        c5z.A00 = context;
        c5z.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66074);
        c5z.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        c5z.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68187);
        c5z.A03 = AbstractC29061Hl.A00(context, fbUserSession, 81992);
        c5z.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        c5z.A02 = AbstractC29061Hl.A00(context, fbUserSession, 100573);
        c5z.A08 = AnonymousClass016.A00(C0RG.A0C, new C22410AlA(str, c5z, 31));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5z;
    }
}
