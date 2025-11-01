package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arclass.common.ARClass;
import com.facebook.cameracore.mediapipeline.dataproviders.facetracker.interfaces.FaceTrackerDataProviderConfig;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.8EV */
/* loaded from: classes5.dex */
public final class C8EV {
    public FaceTrackerDataProviderConfig A00;
    public C8EY A01;
    public final C273418w A04 = C273518x.A00(65663);
    public final C273418w A03 = C273318u.A00(67667);
    public final C273418w A02 = C273518x.A00(65727);

    public static ARClass A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C174848Ee c174848Ee = ARClass.Companion;
        return new ARClass(C1Vd.A00(AbstractC174878Eh.A00, C1CO.A08(), 0));
    }

    public static final FaceTrackerDataProviderConfig A01(C8EV c8ev, int i, boolean z, boolean z2) {
        FaceTrackerDataProviderConfig faceTrackerDataProviderConfig = c8ev.A00;
        if (faceTrackerDataProviderConfig != null) {
            return faceTrackerDataProviderConfig;
        }
        FaceTrackerDataProviderConfig faceTrackerDataProviderConfig2 = new FaceTrackerDataProviderConfig(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS, 70000, 15000, z, z2, i);
        c8ev.A00 = faceTrackerDataProviderConfig2;
        return faceTrackerDataProviderConfig2;
    }

    public C8EY A02() {
        C8EY c8ey = this.A01;
        if (c8ey != null) {
            return c8ey;
        }
        C0M4 c0m4 = this.A04.A00;
        boolean zAc7 = ((FbSharedPreferences) c0m4.get()).Ac7(C8EW.A00, false);
        C8EY c8ey2 = new C8EY(((FbSharedPreferences) c0m4.get()).Ac7(C8EW.A01, false) ? C8EX.A04 : C8EX.A03, zAc7 ? 1 : 0, zAc7);
        this.A01 = c8ey2;
        return c8ey2;
    }
}
