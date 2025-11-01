package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3UE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3UE implements InterfaceC89224Eb {
    public final InterfaceC90464Kc A00;
    public final FbUserSession A01;

    public C3UE(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A00 = new C39701oG(context, EnumC39691oF.A02);
    }

    @Override // p000X.InterfaceC89224Eb
    public InterfaceC90464Kc AnB() {
        return this.A00;
    }
}
