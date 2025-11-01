package com.facebook.fbservice.ops;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import p000X.C1ER;

/* loaded from: classes3.dex */
public interface BlueServiceOperationFactory {
    public static final String BLUESERVICE_NO_AUTH = "BLUESERVICE_NO_AUTH";

    @Deprecated
    C1ER newInstance(String str, Bundle bundle, int i, FbUserSession fbUserSession);

    C1ER newInstance(String str, Bundle bundle, int i, CallerContext callerContext, FbUserSession fbUserSession);

    @Deprecated
    C1ER newInstance(String str, Bundle bundle, FbUserSession fbUserSession);

    @Deprecated
    C1ER newInstance(String str, Bundle bundle, CallerContext callerContext, FbUserSession fbUserSession);

    @Deprecated
    C1ER newInstance_DEPRECATED(String str, Bundle bundle, int i, CallerContext callerContext);
}
