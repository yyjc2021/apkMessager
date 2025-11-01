package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.78O */
/* loaded from: classes4.dex */
public final class C78O {
    public final C273418w A02 = C273518x.A00(131091);
    public final C273418w A03 = C273518x.A00(67656);
    public final C273418w A00 = C273518x.A00(67762);
    public final C273418w A01 = C273518x.A00(67919);

    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(fbUserSession, 0);
        C4A5 c4a5A03 = C1CO.A03();
        if (z2) {
            return false;
        }
        if (z4 || z3 || threadKey.A13() || threadKey.A1R() || threadKey.A15() || threadKey.A1P()) {
            return z ? ((MobileConfigUnsafeContext) c4a5A03).Ac4(72341736189337170L) : ((MobileConfigUnsafeContext) c4a5A03).AcD(C1DO.A0A, 72341736189337170L);
        }
        return false;
    }

    public final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(capabilities, 2);
        return (threadKey.A16() || capabilities.A00(273)) && !((C1YA) this.A03.A00.get()).A00() && ((C34781ei) this.A00.A00.get()).A0p();
    }
}
