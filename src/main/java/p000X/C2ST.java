package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2ST */
/* loaded from: classes2.dex */
public final class C2ST {
    public C52082Sn A00;
    public final FbUserSession A01;

    public C2ST(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
    }

    public final C52082Sn A00() {
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341117714045468L) && this.A00 == null) {
            this.A00 = new C52082Sn();
        }
        return this.A00;
    }
}
