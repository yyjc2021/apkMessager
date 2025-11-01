package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33671FtZ {
    public final G5T A00;

    public C33671FtZ(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, InterfaceC36308HNj interfaceC36308HNj, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        G5T g5t = new G5T();
        g5t.A03 = C1Y9.A02;
        g5t.A05 = C1YE.A01;
        g5t.A00 = context;
        g5t.A02 = fbUserSession;
        g5t.A06 = interfaceC36308HNj;
        g5t.A04 = interfaceC875145m;
        g5t.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = g5t;
    }
}
