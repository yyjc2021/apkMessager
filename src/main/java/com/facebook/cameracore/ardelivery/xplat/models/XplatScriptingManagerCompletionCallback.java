package com.facebook.cameracore.ardelivery.xplat.models;

import java.util.List;
import p000X.C0RU;

/* loaded from: classes9.dex */
public abstract class XplatScriptingManagerCompletionCallback {
    public XplatScriptingManagerCompletionCallback() {
        throw C0RU.createAndThrow();
    }

    public abstract void onFail(String str);

    public abstract void onSuccess(List list, List list2);
}
