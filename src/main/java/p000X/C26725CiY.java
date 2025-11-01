package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26725CiY {
    public final C27861DAv A00;

    public C26725CiY(Context context, FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C27861DAv c27861DAv = new C27861DAv();
        c27861DAv.A03 = C1Y9.A02;
        c27861DAv.A00 = -1;
        c27861DAv.A05 = C1YE.A01;
        c27861DAv.A01 = context;
        c27861DAv.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27861DAv;
    }
}
