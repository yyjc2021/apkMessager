package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6oB */
/* loaded from: classes4.dex */
public final class C144046oB implements InterfaceC90574Ko {
    public final C143916ny A00;
    public final Context A01;
    public final FbUserSession A02;

    public C144046oB(Context context, FbUserSession fbUserSession, C143916ny c143916ny) {
        C24750yX.A0G(c143916ny, 3);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = c143916ny;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return AbstractC31971Xk.A00(this.A01) && C18N.A1X(C1CO.A03(), 72342874355672288L);
    }
}
