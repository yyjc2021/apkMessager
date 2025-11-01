package com.facebook.machineid.interceptor;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import p000X.C19p;
import p000X.C272118f;
import p000X.C59362mL;

/* loaded from: classes2.dex */
public final class FBMachineIdProvider {
    public final C59362mL fbMachineIdUtils = (C59362mL) C272118f.A01(67732);
    public final C19p userSessionManager = (C19p) C272118f.A01(66011);

    public final String getMachineId() {
        String strA02 = this.fbMachineIdUtils.A02();
        return strA02 == null ? "" : strA02;
    }

    public final boolean isLoggedOut() {
        return ((FbUserSessionImpl) this.userSessionManager.A02()).A04;
    }
}
