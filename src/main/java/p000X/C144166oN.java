package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6oN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144166oN implements InterfaceC89224Eb {
    public final FbUserSession A00;
    public final InterfaceC90464Kc A01;

    public C144166oN(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A00 = fbUserSession;
        this.A01 = new C39701oG(context, EnumC39691oF.A04);
    }

    @Override // p000X.InterfaceC89224Eb
    public InterfaceC90464Kc AnB() {
        return this.A01;
    }
}
