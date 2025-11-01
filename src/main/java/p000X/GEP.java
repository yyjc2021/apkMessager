package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GEP {
    public static C34681GdZ A00(Context context, FbUserSession fbUserSession, InterfaceC36370HPv interfaceC36370HPv) {
        CallerContext callerContext = C34681GdZ.A0G;
        C18P.A1I(fbUserSession, context);
        C34681GdZ c34681GdZ = new C34681GdZ();
        c34681GdZ.A01 = fbUserSession;
        c34681GdZ.A00 = context;
        c34681GdZ.A0B = interfaceC36370HPv;
        c34681GdZ.A07 = C273318u.A00(49457);
        c34681GdZ.A0A = AbstractC165607oQ.A0K();
        c34681GdZ.A04 = C273518x.A00(16431);
        c34681GdZ.A08 = C273518x.A00(65733);
        c34681GdZ.A06 = C273318u.A00(131639);
        c34681GdZ.A03 = C273318u.A01(context, 115622);
        c34681GdZ.A05 = C273318u.A01(context, 65947);
        c34681GdZ.A02 = C273318u.A00(132363);
        c34681GdZ.A09 = C273318u.A00(101379);
        c34681GdZ.A0C = AnonymousClass001.A0t();
        c34681GdZ.A0D = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34681GdZ;
    }
}
