package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;

/* renamed from: X.2BR */
/* loaded from: classes2.dex */
public final class C2BR {
    public final C1Ae A00;
    public final C0M4 A01 = C273518x.A00(65727);
    public final C2BS A02;

    public C2BR(C1Ae c1Ae) {
        this.A00 = c1Ae;
        this.A02 = (C2BS) AbstractC272018e.A08(null, c1Ae.A00.A00, 66822);
    }

    public final C2BT A00(Context context, FbUserSession fbUserSession, UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        return new C2BT(context, fbUserSession, this.A01, this.A02, userKey);
    }

    public final C2BT A01(UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        return new C2BT((Context) AbstractC272018e.A08(null, interfaceC76673fl, 66026), fbUserSessionA06, this.A01, this.A02, userKey);
    }
}
