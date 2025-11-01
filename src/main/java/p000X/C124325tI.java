package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.5tI */
/* loaded from: classes4.dex */
public final class C124325tI {
    public final InterfaceC056402f A00;
    public final C273418w A01;
    public final C273418w A02;

    public C124325tI() {
        C29111Hr c29111Hr = C29101Hq.A00;
        Context context = AppContext.A01;
        this.A00 = c29111Hr.A00(context == null ? AppContext.A01() : context);
        this.A02 = C273518x.A00(16424);
        this.A01 = C273318u.A00(16425);
    }

    public static final void A00(FbUserSession fbUserSession, InterfaceC30077E7o interfaceC30077E7o, C124325tI c124325tI) {
        ((C2S9) AbstractC29061Hl.A06(fbUserSession, 65705)).A03(new C22442Alh(4, interfaceC30077E7o, c124325tI, fbUserSession), "should_present_peer_device_change_security_alert", ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36313789582352031L));
    }

    public final void A01(final FbUserSession fbUserSession, final InterfaceC30077E7o interfaceC30077E7o) {
        C24750yX.A0G(interfaceC30077E7o, 1);
        if (((C1CI) this.A02.A00.get()).A0A()) {
            ((C4C8) this.A01.A00.get()).Chn(new Runnable() { // from class: X.5tJ
                public static final String __redex_internal_original_name = "SecurityAlertsManagementController$checkIsPeerDeviceChangeSecurityAlertsEnabled$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C124325tI.A00(fbUserSession, interfaceC30077E7o, this);
                }
            });
        } else {
            A00(fbUserSession, interfaceC30077E7o, this);
        }
    }
}
