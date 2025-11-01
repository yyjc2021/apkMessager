package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.MmZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47689MmZ {
    public final MVL A00;

    public C47689MmZ(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, MigColorScheme migColorScheme, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MVL mvl = new MVL();
        mvl.A03 = C1Y9.A02;
        mvl.A05 = C1YE.A01;
        mvl.A06 = migColorScheme;
        mvl.A04 = interfaceC875145m;
        mvl.A02 = fbUserSession;
        mvl.A01 = c0x0;
        mvl.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mvl;
    }
}
