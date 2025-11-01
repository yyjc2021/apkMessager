package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public abstract class D2X {
    public static C0X0 A00;
    public static FbUserSession A01;
    public static C27542Cx3 A02;
    public static final C273418w A03 = AbstractC22354AkF.A09();

    public static final C27542Cx3 A00(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        if (A02 != null && C24750yX.areEqual(A01, fbUserSession) && C24750yX.areEqual(A00, c0x0)) {
            return A02;
        }
        C27542Cx3 c27542Cx3 = c0x0 != null ? new C27542Cx3(context, c0x0, fbUserSession) : null;
        A02 = c27542Cx3;
        A01 = fbUserSession;
        A00 = c0x0;
        return c27542Cx3;
    }
}
