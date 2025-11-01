package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1Tk */
/* loaded from: classes2.dex */
public final class C1Tk {
    public final C273418w A00 = C273518x.A00(131091);

    public static final InterfaceC90164Io A00(C1Tk c1Tk) {
        return (InterfaceC90164Io) c1Tk.A00.A00.get();
    }

    public static final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342672492667919L);
    }

    public final int A02() {
        return (int) ((MobileConfigUnsafeContext) A00(this)).AxI(36603437874420541L);
    }

    public final boolean A03(ThreadKey threadKey, boolean z) {
        InterfaceC90164Io interfaceC90164IoA00;
        long j;
        if (threadKey.A15()) {
            interfaceC90164IoA00 = A00(this);
            j = 36321962897787344L;
        } else if (threadKey.A1L()) {
            interfaceC90164IoA00 = A00(this);
            j = 36321962898311636L;
        } else {
            boolean zA1J = threadKey.A1J();
            interfaceC90164IoA00 = A00(this);
            j = zA1J ? 36321962898835927L : 36321962897852881L;
        }
        if (z) {
            return ((MobileConfigUnsafeContext) interfaceC90164IoA00).Ac4(j);
        }
        return ((MobileConfigUnsafeContext) interfaceC90164IoA00).AcD(C1DO.A0A, j);
    }
}
