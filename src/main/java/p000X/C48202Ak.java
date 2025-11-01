package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2Ak */
/* loaded from: classes2.dex */
public final class C48202Ak {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;
    public final C1Ae A06;

    public C48202Ak(C1Ae c1Ae) {
        this.A06 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A04 = C273318u.A03(interfaceC76673fl, 65552);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        Context context = (Context) AbstractC272018e.A08(null, interfaceC76673fl, 66026);
        this.A05 = context;
        this.A02 = C27791Ba.A00(context, 131196);
        this.A01 = C273518x.A00(67365);
        this.A03 = C273318u.A03(interfaceC76673fl, 67824);
    }

    public final boolean A00() {
        return Build.VERSION.SDK_INT >= 30 && !((ActivityManager) this.A02.A00.get()).isLowRamDevice();
    }

    public final boolean A01() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A04.A00.get());
        if (!A00() || !((C34331dm) this.A01.A00.get()).A03(fbUserSessionA06, 28)) {
            return false;
        }
        this.A03.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312801731548951L);
    }
}
