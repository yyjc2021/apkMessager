package com.facebook.privacyflowtrigger;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.AbstractC93744aC;
import p000X.AbstractC96454fT;
import p000X.C0M4;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C28051Cd;
import p000X.InterfaceC17960lN;
import p000X.LD1;

/* loaded from: classes4.dex */
public final class PrivacyFlowTriggerAppJob {
    public final C0M4 A00 = AbstractC93744aC.A0H();
    public final C0M4 A01 = AbstractC93744aC.A0F();

    public static void A00(FbUserSession fbUserSession, PrivacyFlowTriggerAppJob privacyFlowTriggerAppJob) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (fbUserSessionImpl.A04) {
            return;
        }
        String str = fbUserSessionImpl.A00;
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315009344742730L)) {
            C28051Cd c28051Cd = (C28051Cd) AbstractC96454fT.A02.A06(str);
            C28051Cd c28051Cd2 = (C28051Cd) AbstractC96454fT.A01.A06(str);
            long jNow = ((InterfaceC17960lN) privacyFlowTriggerAppJob.A00.get()).now();
            long jAxM = ((FbSharedPreferences) privacyFlowTriggerAppJob.A01.get()).AxM(c28051Cd2, 0L);
            if (jNow >= jAxM && jNow < jAxM + ((FbSharedPreferences) r4.get()).Atr(c28051Cd, 0)) {
                return;
            }
        }
        ((LD1) C1C7.A04(fbUserSession, 49566)).A02();
    }
}
