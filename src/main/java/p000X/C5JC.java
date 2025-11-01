package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.fcm.FcmListenerService;

/* renamed from: X.5JC */
/* loaded from: classes4.dex */
public final class C5JC implements InterfaceC164867mt {
    public final C273418w A00 = C273518x.A00(131153);
    public final C02P A03 = (C02P) C272118f.A01(131141);
    public final C5JA A04 = (C5JA) C272118f.A01(49268);
    public final C83233tX A02 = (C83233tX) C272118f.A01(32877);
    public final C273418w A01 = C273518x.A00(16645);

    private final boolean A00(FbUserSession fbUserSession) {
        if (!((FbUserSessionImpl) fbUserSession).A04) {
            return true;
        }
        C02P c02p = C02P.A0Q;
        C02P c02p2 = this.A03;
        if (c02p == c02p2 || C02P.A0D == c02p2) {
            return ((TriState) C272118f.A01(66152)).asBoolean(false);
        }
        return false;
    }

    @Override // p000X.InterfaceC164867mt
    public void AEu() {
        String str;
        C1ZI c1ziA00 = ((C1ZH) C273418w.A0D(this.A01)).A00("notification_instance");
        if (BbZ()) {
            FbUserSession fbUserSessionA03 = C1BN.A03();
            if (A00(fbUserSessionA03)) {
                c1ziA00.Bet("FCM", "Check Registration");
                ((C5JD) C273418w.A0D(this.A00)).A05(fbUserSessionA03, false);
                return;
            }
            str = "Check registration not valid";
        } else {
            str = "Service not available (checkRegistration)";
        }
        c1ziA00.Bet("FCM", str);
    }

    @Override // p000X.InterfaceC164867mt
    public void AQW() {
        boolean zBbZ = BbZ();
        C1ZI c1ziA00 = ((C1ZH) C273418w.A0D(this.A01)).A00("notification_instance");
        if (!zBbZ) {
            c1ziA00.Bet("FCM", "Service not available (enableIfServiceSupported)");
            return;
        }
        c1ziA00.Bet("FCM", "Ensure firebase initialized");
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C5JD c5jd = (C5JD) C273418w.A0D(this.A00);
        C24750yX.A0G(fbUserSessionA03, 0);
        ((C4FF) C273418w.A0D(c5jd.A03)).ARl(fbUserSessionA03);
        this.A02.A04(null, FcmListenerService.class);
    }

    @Override // p000X.InterfaceC164867mt
    public void AVQ() {
        if (BbZ() && A00(C1BN.A03())) {
            ((C5JD) C273418w.A0D(this.A00)).A03(0);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public EnumC32161Yh BDM() {
        return EnumC32161Yh.FCM;
    }

    @Override // p000X.InterfaceC164867mt
    public boolean BbZ() {
        return this.A02.A05(EnumC32161Yh.FCM);
    }

    @Override // p000X.InterfaceC164867mt
    public void Cmd() {
        C1ZI c1ziA00 = ((C1ZH) C273418w.A0D(this.A01)).A00("notification_instance");
        if (!BbZ()) {
            c1ziA00.Bet("FCM", "Service not available (registerPush)");
            return;
        }
        c1ziA00.Bet("FCM", "Register Push");
        ((C5JD) C273418w.A0D(this.A00)).A05(C1BN.A03(), true);
    }

    @Override // p000X.InterfaceC164867mt
    public void Cr0(String str) {
        if (BbZ()) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            if (A00(fbUserSessionA06)) {
                C5JD c5jd = (C5JD) this.A00.A00.get();
                C24750yX.A0G(fbUserSessionA06, 0);
                C5JF c5jf = c5jd.A09;
                C5JE c5je = c5jd.A08;
                ((FbSharedPreferences) ((C88904Cn) c5jd.A04.A00.get()).A00.get()).edit().putBoolean(C88904Cn.A01, (c5jf.A02(str, c5je.A01, c5je.A00) & 1) != 0).commit();
            }
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void DH5(String str, boolean z) {
        if (BbZ()) {
            if (str == null) {
                str = "";
            }
            this.A04.A0A(EnumC32161Yh.FCM, str, z);
        }
    }
}
