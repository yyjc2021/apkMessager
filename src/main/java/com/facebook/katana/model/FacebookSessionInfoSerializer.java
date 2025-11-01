package com.facebook.katana.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class FacebookSessionInfoSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new FacebookSessionInfoSerializer(), FacebookSessionInfo.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        FacebookSessionInfo facebookSessionInfo = (FacebookSessionInfo) obj;
        if (facebookSessionInfo == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "username", facebookSessionInfo.username);
        AbstractC39481nm.A0E(c4mk, "session_key", facebookSessionInfo.sessionKey);
        AbstractC39481nm.A0E(c4mk, "secret", facebookSessionInfo.sessionSecret);
        AbstractC39481nm.A0E(c4mk, "access_token", facebookSessionInfo.oAuthToken);
        long j = facebookSessionInfo.userId;
        c4mk.A16("uid");
        c4mk.A0u(j);
        AbstractC39481nm.A0E(c4mk, "machine_id", facebookSessionInfo.machineID);
        AbstractC39481nm.A0E(c4mk, "error_data", facebookSessionInfo.errorData);
        AbstractC39481nm.A0E(c4mk, "filter", facebookSessionInfo.mFilterKey);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, facebookSessionInfo.mMyself, "profile");
        AbstractC39481nm.A0E(c4mk, "analytics_claim", facebookSessionInfo.analyticsClaim);
        AbstractC39481nm.A0E(c4mk, "active_uid", facebookSessionInfo.activeUserId);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "session_cookies", facebookSessionInfo.getSessionCookies());
        c4mk.A0j();
    }
}
