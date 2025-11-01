package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.88e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1734788e {
    public static C82N A00(BTQ btq) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return new C82N(new C186308pm(null, 2047, false, false, false), btq, new C88f(false, null, true, false, false, false, false, false, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314292089790759L), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314292089856296L), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314292091232572L)), new C88g(0, false, false, false), C0RG.A00, "playback_default", false, false);
    }
}
