package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33657FtL {
    public final C34409GPz A00;

    public C33657FtL(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C33843Fwl c33843Fwl, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C34409GPz c34409GPz = new C34409GPz();
        c34409GPz.A03 = C1Y9.A02;
        c34409GPz.A0K = C1YE.A01;
        c34409GPz.A00 = context;
        c34409GPz.A05 = c33843Fwl;
        c34409GPz.A04 = interfaceC875145m;
        c34409GPz.A01 = c0x0;
        c34409GPz.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34409GPz;
    }
}
