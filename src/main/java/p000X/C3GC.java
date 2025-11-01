package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.3GC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3GC {
    public final C3Ir A00;

    public C3GC(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C61622qr c61622qr, Long l, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C3Ir c3Ir = new C3Ir();
        c3Ir.A03 = C1Y9.A02;
        c3Ir.A0A = C1YE.A01;
        c3Ir.A00 = context;
        c3Ir.A04 = interfaceC875145m;
        c3Ir.A01 = c0x0;
        c3Ir.A05 = c61622qr;
        c3Ir.A02 = fbUserSession;
        c3Ir.A0B = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3Ir;
    }
}
