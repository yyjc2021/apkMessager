package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2cU */
/* loaded from: classes2.dex */
public final class C54862cU {
    public static final void A00(C2D2 c2d2, C2CD c2cd) {
        try {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342809931556009L)) {
                String strA03 = C24750yX.A03(c2cd.A05);
                if (AbstractC47238Mel.A00(fbUserSessionA06).A01(strA03)) {
                    C24750yX.A0G(fbUserSessionA06, 0);
                    ((C26183CWr) C1C7.A05(fbUserSessionA06, 83141)).A00(c2d2, strA03);
                }
            }
        } catch (Exception e) {
            C18960nH.A0H("OnDeviceNudityInferenceAnalyzer", "Error in OnDeviceNudityInferenceAnalyzer", e);
        }
    }
}
