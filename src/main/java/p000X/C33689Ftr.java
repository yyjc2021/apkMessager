package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33689Ftr {
    public final C34438GRy A00;

    public C33689Ftr(Context context, FbUserSession fbUserSession, C34443GSd c34443GSd, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C34438GRy c34438GRy = new C34438GRy();
        c34438GRy.A02 = C1Y9.A02;
        c34438GRy.A06 = C1YE.A01;
        c34438GRy.A01 = fbUserSession;
        c34438GRy.A00 = context;
        c34438GRy.A07 = c34443GSd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34438GRy;
    }
}
