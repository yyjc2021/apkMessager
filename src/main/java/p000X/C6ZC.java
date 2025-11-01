package p000X;

import android.content.Context;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6ZC */
/* loaded from: classes4.dex */
public final class C6ZC {
    public final C0M4 A00;
    public final C43961wV A01;
    public final Context A02;
    public final FbUserSession A03;
    public final InterfaceC187048r6 A04;

    public C6ZC(Context context, ViewStub viewStub, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(viewStub, 3);
        C24750yX.A0G(interfaceC187048r6, 4);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A04 = interfaceC187048r6;
        this.A01 = C43961wV.A00(viewStub);
        this.A00 = C273318u.A01(context, 66203);
        C273318u.A01(context, 68314);
    }
}
