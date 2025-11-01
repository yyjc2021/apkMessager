package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class G6L {
    public final boolean A00(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (!ECI.A0L().A03(fbUserSession, 61)) {
            return false;
        }
        if (C18N.A1X(C1CO.A08(), 36325626503781029L)) {
            return true;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1doA01 = C1DO.A07;
        if (!C18N.A1V(c1doA01, interfaceC90164IoA08, 36315524740818786L)) {
            return false;
        }
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        if (!z) {
            c1doA01 = C1DO.A01(new C1DO().A02());
            ((AbstractC62132rj) c1doA01).A00 = true;
        }
        return C18N.A1V(c1doA01, interfaceC90164IoA082, 36315524740687712L);
    }
}
