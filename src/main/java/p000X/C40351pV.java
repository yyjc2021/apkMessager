package p000X;

import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1pV */
/* loaded from: classes2.dex */
public final class C40351pV {
    public final C273418w A01 = C273518x.A00(131141);
    public final C273418w A00 = C273518x.A00(131160);

    public static final boolean A00(FbUserSession fbUserSession) {
        if (!C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A0B(fbUserSession, 0), 36318024411723048L)) {
            if (!C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A08(), 36318024412116269L)) {
                return false;
            }
        }
        return true;
    }

    @NeverInline
    public static final boolean A01(FbUserSession fbUserSession) {
        return C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A0A(fbUserSession), 36322667271834904L);
    }

    public static final boolean A02(FbUserSession fbUserSession, C40351pV c40351pV) {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1doA01 = C1DO.A01(new C1DO());
        ((AbstractC62132rj) c1doA01).A00 = true;
        C1DO c1doA012 = C1DO.A01(c1doA01);
        c1doA012.A05 = true;
        long jAxU = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxU(c1doA012, 36599718432478318L);
        return ((C5YU) C1C7.A01(null, null, fbUserSession, 100671)).A00() || (jAxU > 0 && TimeUnit.MILLISECONDS.toSeconds(((InterfaceC17960lN) c40351pV.A00.A00.get()).now()) > jAxU);
    }

    public final boolean A03() {
        C0M4 c0m4 = this.A01.A00;
        return c0m4.get() == C02P.A0Q || c0m4.get() == C02P.A0j;
    }

    public final boolean A04() {
        C0M4 c0m4 = this.A01.A00;
        return c0m4.get() == C02P.A0Q || C18N.A1X(C1CO.A08(), 36314073042591812L) || (c0m4.get() == C02P.A0j && Build.VERSION.SDK_INT >= 31);
    }

    @NeverInline
    public final boolean A05(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A02(fbUserSession, this) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318243456169602L);
    }

    public final boolean A06(FbUserSession fbUserSession) {
        if (A02(fbUserSession, this)) {
            return C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A08(), 36318024411854122L);
        }
        return false;
    }

    public final boolean A07(FbUserSession fbUserSession) {
        if (A02(fbUserSession, this)) {
            return C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A08(), 36318024411788585L);
        }
        return false;
    }
}
