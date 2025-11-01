package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Czu */
/* loaded from: classes6.dex */
public final class C27685Czu {
    public static C27560CxZ A00(Context context, FbUserSession fbUserSession, InterfaceC36308HNj interfaceC36308HNj) {
        C18Q.A0W(context, fbUserSession, interfaceC36308HNj);
        C27560CxZ c27560CxZ = new C27560CxZ();
        c27560CxZ.A00 = fbUserSession;
        c27560CxZ.A08 = interfaceC36308HNj;
        c27560CxZ.A04 = C273318u.A01(context, 98577);
        c27560CxZ.A03 = AbstractC22354AkF.A0U(context);
        c27560CxZ.A05 = C273318u.A01(context, 82839);
        c27560CxZ.A06 = AbstractC29061Hl.A00(context, fbUserSession, 82869);
        c27560CxZ.A02 = C273318u.A01(context, 82836);
        c27560CxZ.A01 = AbstractC29061Hl.A00(context, fbUserSession, 67685);
        c27560CxZ.A0B = AnonymousClass016.A00(C0RG.A00, C22408Al8.A08(context, c27560CxZ, 17));
        c27560CxZ.A07 = new C26762Cj9(c27560CxZ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27560CxZ;
    }
}
