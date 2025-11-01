package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33656FtK {
    public final C34072G3i A00;

    public C33656FtK(FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C34072G3i c34072G3i = new C34072G3i();
        c34072G3i.A01 = C1Y9.A02;
        c34072G3i.A03 = C1YE.A01;
        c34072G3i.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34072G3i;
    }
}
