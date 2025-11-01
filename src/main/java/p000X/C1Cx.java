package p000X;

import com.facebook.endtoend.EndToEnd;
import com.facebook.mobileconfig.init.MobileConfigInit;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.1Cx, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Cx {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C1B0 c1b0, MobileConfigInit mobileConfigInit, String str) {
        boolean z;
        C24750yX.A0G(c1b0, 1);
        if (AbstractC28171Cy.A00()) {
            String property = System.getProperty("should_crash_on_mobileconfig_forced_fetch_failure");
            if (!Boolean.valueOf(property).booleanValue()) {
                z = ConstantsKt.CAMERA_ID_BACK.equals(property);
            }
            if (EndToEnd.isRunningEndToEndTest() && EndToEnd.A00() != null && "Sessionless".equals(str)) {
                C18960nH.A03(C1Cx.class, "Skipping session less MobileConfig fetch, only fetching session based MobileConfig");
                return;
            }
            c1b0.A0L();
            InterfaceC90144Im interfaceC90144ImAxm = c1b0.Axm();
            if (!interfaceC90144ImAxm.isValid()) {
                C18960nH.A0C(C1Cx.class, "%s: Forced config fetch skipped, manager is not valid", str);
                if (z) {
                    throw AbstractC10760Rg.A06(str, " forced mobile config fetch failed: Manager holder is not valid");
                }
                return;
            }
            if (mobileConfigInit != null) {
                mobileConfigInit.initNetwork(interfaceC90144ImAxm);
            }
            C94744c8 c94744c8 = new C94744c8();
            c94744c8.A03 = true;
            c94744c8.A00 = 60000;
            if (interfaceC90144ImAxm.updateConfigs(c94744c8)) {
                C272118f.A01(66193);
                long jNow = C18P.A0P().now();
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                C43I c43i = (C43I) AbstractC272018e.A05(32918);
                C48c c48cEdit = fbSharedPreferencesA0W.edit();
                C28051Cd c28051CdA00 = c43i.A00();
                C24750yX.A0C(c28051CdA00);
                c48cEdit.CkB(c28051CdA00, jNow);
                c48cEdit.commit();
            } else {
                C18960nH.A0B(C1Cx.class, "%s: Config fetch failed", str);
                if (z) {
                    throw AbstractC10760Rg.A06(str, " forced mobile config fetch failed");
                }
            }
            c1b0.A0M();
        }
    }
}
