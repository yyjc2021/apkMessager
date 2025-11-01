package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26724CiX {
    public final CUx A00;

    public C26724CiX(Context context, FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        CUx cUx = new CUx();
        cUx.A02 = C1Y9.A02;
        cUx.A04 = C1YE.A01;
        cUx.A00 = context;
        cUx.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cUx;
    }
}
