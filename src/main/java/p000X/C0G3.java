package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.0G3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0G3 {
    public final Context A00 = FbInjector.A00();
    public final C02P A01 = (C02P) C272118f.A01(131141);

    public boolean A03() {
        C02P c02p = C02P.A0Q;
        C02P c02p2 = this.A01;
        return c02p == c02p2 || C02P.A0D == c02p2 || C02P.A0X == c02p2;
    }

    public static boolean A00() {
        return !A01() && ((MobileConfigUnsafeContext) C1CO.A07()).Ac4(2342157649191182981L);
    }

    public static boolean A01() {
        return ((MobileConfigUnsafeContext) C1CO.A07()).Ac4(36314639977423492L);
    }

    public Integer A02(FbUserSession fbUserSession) {
        if (!A04(fbUserSession)) {
            return null;
        }
        this.A00.getPackageName();
        return Integer.valueOf(MapboxConstants.ANIMATION_DURATION);
    }

    public boolean A04(FbUserSession fbUserSession) {
        if (!A03() || fbUserSession.BYy() || C0G4.A00(this.A00) == null) {
            return false;
        }
        return A00();
    }
}
