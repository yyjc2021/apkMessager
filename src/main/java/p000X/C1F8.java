package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.MobileConfigDependenciesInFBApps;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.common.MobileConfigContextTracker;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.1F8 */
/* loaded from: classes2.dex */
public final class C1F8 {
    public final C273418w A00 = C273518x.A00(65728);
    public final C273418w A01 = C273518x.A00(131128);

    /* JADX WARN: Removed duplicated region for block: B:42:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession) {
        boolean z;
        boolean z2;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (fbUserSessionImpl.A04 || AbstractC272018e.A05(66266) == null) {
            return false;
        }
        String str = fbUserSessionImpl.A02;
        if (AbstractC272018e.A05(66266) == null) {
            return false;
        }
        if (str.length() != 0) {
            z = str.equals(ConstantsKt.CAMERA_ID_FRONT) ? false : true;
        }
        String str2 = (String) AbstractC272018e.A05(66266);
        if (str2 == null || str2.length() == 0) {
            z2 = false;
        } else {
            boolean zEquals = str2.equals(ConstantsKt.CAMERA_ID_FRONT);
            z2 = true;
            if (zEquals) {
            }
        }
        return z && z2;
    }

    public synchronized void A01(int i) {
        String str = (String) AbstractC272018e.A05(66266);
        if (str != null && str.length() != 0 && !str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            C19U.A01((MobileConfigContextTracker) C272118f.A01(65801)).A03(AbstractC10760Rg.A0Z(str, "_aid"), i);
        }
    }

    public void A02(InterfaceC90144Im interfaceC90144Im, AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00 = C1Ao.A00(interfaceC90144Im);
        if (mobileConfigManagerHolderImplA00 == null || mobileConfigManagerHolderImplA00.isNetworkServiceSet() || !MobileConfigDependenciesInFBApps.setNetworkServiceInternal(mobileConfigManagerHolderImplA00, (TigonServiceHolder) C1C7.A01(null, null, anonymousClass473, 16851), true)) {
            return;
        }
        mobileConfigManagerHolderImplA00.SET_NETWORK_SERVICE_SIGNAL.countDown();
    }
}
