package com.facebook.messaging.baselinechecking;

import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class BaselineProfileAppJob {
    public final Context A00;

    public BaselineProfileAppJob() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
    }
}
