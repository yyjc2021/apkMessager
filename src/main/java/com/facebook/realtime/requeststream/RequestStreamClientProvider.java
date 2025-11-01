package com.facebook.realtime.requeststream;

import com.facebook.auth.usersession.FbUserSession;
import p000X.C1C7;
import p000X.C272118f;

/* loaded from: classes5.dex */
public class RequestStreamClientProvider {
    public FbUserSession mFbUserSession;

    private RequestStreamClient getDGWRequestStreamClient() {
        return (RequestStreamClient) C1C7.A04(this.mFbUserSession, 49639);
    }

    private RequestStreamClient getMQTTRequestStreamClient() {
        return (RequestStreamClient) C272118f.A01(69561);
    }
}
