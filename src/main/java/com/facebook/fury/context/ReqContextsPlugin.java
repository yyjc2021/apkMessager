package com.facebook.fury.context;

import p000X.C0w0;

/* loaded from: classes.dex */
public interface ReqContextsPlugin {
    boolean accepts(ReqContext reqContext);

    ReqContext continueReqContext(ReqContext reqContext, String str, int i, int i2, C0w0 c0w0);

    ReqContext create(String str, int i, C0w0 c0w0);

    void deactivate(ReqContext reqContext);

    void fail(ReqContext reqContext, Throwable th);

    ReqContext getActive();

    void reset();
}
