package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.7dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159337dT implements InterfaceC162997jj {
    public static final C159337dT A00 = new C159337dT();

    @Override // p000X.InterfaceC162997jj
    public boolean BaR(FbUserSession fbUserSession, Capabilities capabilities) {
        C24750yX.A0I(fbUserSession, capabilities);
        if (!capabilities.A00(152)) {
            return false;
        }
        if (capabilities.A00(223)) {
            return true;
        }
        return C18N.A1X(C1CO.A08(), 36318990787885912L);
    }
}
