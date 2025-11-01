package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fto, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33686Fto {
    public final C32727FaC A00;

    public C33686Fto(Context context, FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32727FaC c32727FaC = new C32727FaC();
        c32727FaC.A02 = C1Y9.A02;
        c32727FaC.A03 = C1YE.A01;
        c32727FaC.A00 = context;
        c32727FaC.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32727FaC;
    }
}
