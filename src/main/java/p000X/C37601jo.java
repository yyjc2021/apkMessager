package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1jo */
/* loaded from: classes2.dex */
public final class C37601jo {
    public final C273418w A01 = C273518x.A00(131091);
    public final C273418w A00 = C273518x.A00(68228);

    public static final InterfaceC90164Io A00(C37601jo c37601jo) {
        return (InterfaceC90164Io) c37601jo.A01.A00.get();
    }

    public final int A01() {
        return (int) ((MobileConfigUnsafeContext) A00(this)).AxI(36604460076113084L);
    }

    public final int A02(FbUserSession fbUserSession) {
        InterfaceC90164Io interfaceC90164IoA00;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        if (C18N.A1X(A00(this), 36322985102429847L) || C18N.A1X(A00(this), 36322985099021957L)) {
            interfaceC90164IoA00 = A00(this);
            j = 36604460077489348L;
        } else {
            interfaceC90164IoA00 = A00(this);
            j = 36604460077554885L;
        }
        return C18N.A08(interfaceC90164IoA00, j);
    }

    public final boolean A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return C1CL.A02(fbUserSession).A02() && ((MobileConfigUnsafeContext) A00(this)).Ac4(36323079588171624L);
    }
}
