package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cib, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26728Cib {
    public final C27766D3b A00;

    public C26728Cib(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, CJW cjw, String str, boolean z) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C27766D3b c27766D3b = new C27766D3b();
        c27766D3b.A02 = C1Y9.A02;
        c27766D3b.A04 = C1YE.A01;
        c27766D3b.A01 = fbUserSession;
        c27766D3b.A00 = context;
        c27766D3b.A03 = interfaceC875145m;
        c27766D3b.A08 = z;
        c27766D3b.A06 = cjw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27766D3b;
    }
}
