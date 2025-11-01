package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arclass.common.ARClass;
import com.facebook.cameracore.mediapipeline.dataproviders.facetracker.interfaces.FaceTrackerDataProviderConfig;
import com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces.FrameBrightnessDataProviderConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8EZ */
/* loaded from: classes5.dex */
public final class C8EZ {
    public final C273418w A00 = C273518x.A00(66471);
    public final C273418w A03 = C273318u.A00(67667);
    public final C273418w A02 = C273518x.A00(65727);
    public final C273418w A01 = C273318u.A00(66468);
    public final C8EV A04 = (C8EV) AbstractC272018e.A05(68403);

    public C174888Ek A00(FbUserSession fbUserSession) {
        FaceTrackerDataProviderConfig faceTrackerDataProviderConfig;
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAcD = mobileConfigUnsafeContext.AcD(c1do, 36311508946324733L);
        int iAxU = (int) mobileConfigUnsafeContext.AxU(c1do, 36595376223423240L);
        C0M4 c0m4 = this.A03.A00;
        ((C8Ea) c0m4.get()).A01 = "messenger_rtc";
        this.A01.A00.get();
        C174838Ec c174838Ec = (C174838Ec) this.A00.A00.get();
        C8Ea c8Ea = (C8Ea) c0m4.get();
        C8EV c8ev = this.A04;
        ARClass aRClassA00 = C8EV.A00();
        C0NH c0nh = (C0NH) this.A02.A00.get();
        if (zAcD) {
            faceTrackerDataProviderConfig = C8EV.A01(c8ev, 0, false, true);
        } else {
            faceTrackerDataProviderConfig = c8ev.A00;
            if (faceTrackerDataProviderConfig == null) {
                faceTrackerDataProviderConfig = new FaceTrackerDataProviderConfig(iAxU, 70000, 15000, false, false, 0);
                c8ev.A00 = faceTrackerDataProviderConfig;
            }
        }
        return new C174888Ek(aRClassA00, faceTrackerDataProviderConfig, new FrameBrightnessDataProviderConfig(0, 0, 0, 7, null), c174838Ec, c8Ea, c0nh, "messenger_rtc", null);
    }
}
