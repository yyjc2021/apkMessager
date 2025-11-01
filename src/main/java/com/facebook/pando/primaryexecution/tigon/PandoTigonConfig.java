package com.facebook.pando.primaryexecution.tigon;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C24750yX;
import p000X.OQN;

/* loaded from: classes9.dex */
public final class PandoTigonConfig {
    public final boolean failNetworkOnZeroTimeout;
    public final Function2 headers;
    public final Function0 requestUrl;
    public final boolean shouldGzipCompressBody;

    public PandoTigonConfig(Function2 function2, Function0 function0, boolean z, boolean z2) {
        C24750yX.A0G(function2, 1);
        this.headers = function2;
        this.requestUrl = function0;
        this.failNetworkOnZeroTimeout = z;
        this.shouldGzipCompressBody = z2;
    }

    public final boolean getFailNetworkOnZeroTimeout() {
        return this.failNetworkOnZeroTimeout;
    }

    public final Map getHeaders(String str, String str2) {
        C24750yX.A0I(str, str2);
        return (Map) this.headers.invoke(str, str2);
    }

    public final String getRequestUrl() {
        Function0 function0 = this.requestUrl;
        if (function0 != null) {
            return (String) function0.invoke();
        }
        return null;
    }

    public final boolean getShouldGzipCompressBody() {
        return this.shouldGzipCompressBody;
    }

    public /* synthetic */ PandoTigonConfig(Function2 function2, Function0 function0, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? OQN.A00 : function2, (i & 2) != 0 ? null : function0, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }

    public PandoTigonConfig() {
        this(OQN.A00, null, false, false);
    }
}
