package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.4dC */
/* loaded from: classes4.dex */
public final class C95284dC implements InterfaceC12750aj {
    public Context A00;
    public FbUserSession A01;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        C18P.A1I(fbUserSession, context);
        C46936MXa c46936MXa = new C46936MXa();
        c46936MXa.A01 = fbUserSession;
        c46936MXa.A00 = context;
        c46936MXa.A02 = C273318u.A00(148095);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46936MXa;
    }
}
