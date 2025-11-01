package com.facebook.pando.primaryexecution.runtimedefaults;

import com.facebook.jni.HybridData;
import com.facebook.nativeutil.NativeMap;
import com.facebook.pando.PandoPrimaryExecution;
import p000X.C20050pB;
import p000X.C47283MfW;

/* loaded from: classes9.dex */
public final class PandoRuntimeDefaultsService extends PandoPrimaryExecution {
    public static final C47283MfW Companion = new C47283MfW();

    static {
        C20050pB.loadLibrary("pando-client-runtimedefaults-jni");
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution, NativeMap nativeMap, NativeMap nativeMap2, NativeMap nativeMap3);
}
