package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFs */
/* loaded from: classes7.dex */
public final class C34269GFs {
    public static C32984Fgh A00(Context context, FbUserSession fbUserSession, String str) {
        C18Q.A0W(context, fbUserSession, str);
        C32984Fgh c32984Fgh = new C32984Fgh();
        c32984Fgh.A00 = context;
        c32984Fgh.A01 = fbUserSession;
        c32984Fgh.A05 = str;
        c32984Fgh.A03 = C273318u.A01(context, 99325);
        c32984Fgh.A02 = C273318u.A01(context, 99345);
        c32984Fgh.A04 = ECG.A0L();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32984Fgh;
    }
}
