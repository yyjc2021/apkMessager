package p000X;

import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.4g3 */
/* loaded from: classes4.dex */
public final class C96774g3 {
    public static final int A00 = Build.VERSION.SDK_INT;

    public static final InterfaceC88924Cq A00(Class cls) {
        InterfaceC88924Cq interfaceC88924CqA03 = cls.equals(C114465Zo.class) ? C1CO.A03() : C1CO.A08();
        if (interfaceC88924CqA03 != null) {
            return interfaceC88924CqA03;
        }
        C24750yX.A0K(interfaceC88924CqA03, "null cannot be cast to non-null type com.facebook.mobileconfig.factory.MobileConfigSafeContext<UnitType of com.facebook.common.jit.jitdi.JitVersionedMobileConfig.resolveMobileConfig>");
        throw C0RU.createAndThrow();
    }

    public final double A01(FbUserSession fbUserSession, C28471Ev c28471Ev) {
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC88924Cq interfaceC88924CqA00 = A00(C114455Zn.class);
        if (28 - A00 != 0 || c28471Ev == null) {
            return 0.0d;
        }
        return interfaceC88924CqA00.AkN(c28471Ev);
    }

    public final int A02(FbUserSession fbUserSession, C28471Ev c28471Ev, int i) {
        C24750yX.A0G(fbUserSession, 0);
        return (28 - A00 != 0 || c28471Ev == null) ? i : C1Vd.A00(c28471Ev, A00(C114455Zn.class), i);
    }

    public final boolean A03(FbUserSession fbUserSession, C28471Ev c28471Ev, Class cls) {
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC88924Cq interfaceC88924CqA00 = A00(cls);
        if (28 - A00 != 0 || c28471Ev == null) {
            return false;
        }
        return interfaceC88924CqA00.Ac9(c28471Ev);
    }
}
