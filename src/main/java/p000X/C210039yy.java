package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9yy */
/* loaded from: classes5.dex */
public final class C210039yy {
    public static C197319Re A00(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 2);
        C197319Re c197319Re = new C197319Re(str);
        c197319Re.A01 = fbUserSession;
        c197319Re.A00 = context;
        c197319Re.A05 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        c197319Re.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66083);
        c197319Re.A07 = AbstractC29061Hl.A00(context, fbUserSession, 69158);
        c197319Re.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        c197319Re.A02 = C273318u.A01(context, 68444);
        c197319Re.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        c197319Re.A04 = C273318u.A01(context, 100626);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197319Re;
    }
}
