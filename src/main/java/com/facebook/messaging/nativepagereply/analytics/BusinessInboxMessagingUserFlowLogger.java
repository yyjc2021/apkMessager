package com.facebook.messaging.nativepagereply.analytics;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import p000X.C0M4;
import p000X.C1CL;
import p000X.C271818c;

/* loaded from: classes2.dex */
public final class BusinessInboxMessagingUserFlowLogger {
    public final C0M4 A04 = new C271818c(65687);
    public long A00 = 0;
    public boolean A02 = false;
    public boolean A03 = false;
    public boolean A01 = false;

    public static void A00(FbUserSession fbUserSession, BusinessInboxMessagingUserFlowLogger businessInboxMessagingUserFlowLogger, String str, int i) {
        C0M4 c0m4 = businessInboxMessagingUserFlowLogger.A04;
        businessInboxMessagingUserFlowLogger.A00 = ((UserFlowLogger) c0m4.get()).generateNewFlowId(i);
        UserFlowConfig userFlowConfig = new UserFlowConfig(str, false);
        userFlowConfig.mTtlMs = 600000L;
        ((UserFlowLogger) c0m4.get()).flowStart(businessInboxMessagingUserFlowLogger.A00, userFlowConfig);
        String str2 = C1CL.A01(fbUserSession).mUserId;
        if (str2 != null) {
            ((UserFlowLogger) c0m4.get()).flowAnnotate(businessInboxMessagingUserFlowLogger.A00, "admin_id", str2);
        }
        if (C1CL.A02(fbUserSession).mIsPageContext) {
            ((UserFlowLogger) c0m4.get()).flowAnnotate(businessInboxMessagingUserFlowLogger.A00, "page_id", ((FbUserSessionImpl) fbUserSession).A00);
        }
    }
}
