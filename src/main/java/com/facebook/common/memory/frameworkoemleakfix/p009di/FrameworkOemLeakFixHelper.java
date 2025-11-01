package com.facebook.common.memory.frameworkoemleakfix.p009di;

import android.app.Application;
import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.C0RU;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class FrameworkOemLeakFixHelper {
    public final Application A00;

    public FrameworkOemLeakFixHelper() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A0K(contextA00, "null cannot be cast to non-null type android.app.Application");
            throw C0RU.createAndThrow();
        }
        this.A00 = (Application) contextA00;
    }
}
