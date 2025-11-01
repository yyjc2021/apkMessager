package com.facebook.papaya.client;

import android.content.ComponentName;
import android.content.Context;
import com.facebook.jni.HybridClassBase;
import com.facebook.papaya.client.engine.IEngineFactory;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.facebook.papaya.log.LogSink;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC165637oT;
import p000X.AbstractC22353AkE;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.EnumC118635iH;

/* loaded from: classes10.dex */
public final class PapayaJNI extends HybridClassBase {
    public static final PapayaJNI INSTANCE = new PapayaJNI();

    static {
        C20050pB.loadLibrary("papaya");
    }

    public static final void addLogSink(String str, EnumC118635iH enumC118635iH, LogSink logSink) {
        AbstractC93764aE.A13(str, enumC118635iH, logSink);
        nativeAddLogSink(str, enumC118635iH.value, logSink);
    }

    public static final void cancelAllExecutors() {
        nativeCancelAllExecutors();
    }

    public static final void cancelExecutor(String str, String str2) {
        C24750yX.A0I(str, str2);
        nativeCancelExecutor(str, str2);
    }

    public static final synchronized void initialize(String str, ImmutableSet immutableSet, Context context, ComponentName componentName, String str2, String str3, ImmutableMap immutableMap) {
        AbstractC93764aE.A13(str, immutableSet, context);
        C18O.A1O(componentName, 3, immutableMap);
        nativeInitialize(str, immutableSet, AbstractC22353AkE.A08(context), componentName, str2, str3, immutableMap);
    }

    public static final native void nativeAddLogSink(String str, int i, LogSink logSink);

    public static final native void nativeCancelAllExecutors();

    public static final native void nativeCancelExecutor(String str, String str2);

    public static final native void nativeInitialize(String str, Set set, Context context, ComponentName componentName, String str2, String str3, Map map);

    public static final native void nativeRegisterEngine(String str, IEngineFactory iEngineFactory);

    public static final native void nativeReset();

    public static final native void nativeResetScheduler();

    public static final native void nativeRun(Map map);

    public static final native void nativeSetCallback(ICallback iCallback);

    public static final native void nativeStop();

    public static final native void nativeSubmitExecutor(String str, String str2);

    public static final native void nativeUninitialize();

    public static final void registerEngine(String str, IEngineFactory iEngineFactory) {
        C24750yX.A0I(str, iEngineFactory);
        nativeRegisterEngine(str, iEngineFactory);
    }

    public static final void reset() {
        nativeReset();
    }

    public static final void resetScheduler() {
        nativeResetScheduler();
    }

    public static final void run(PapayaRestrictions papayaRestrictions) {
        C24750yX.A0G(papayaRestrictions, 0);
        if (AbstractC165637oT.A1V()) {
            throw AnonymousClass001.A0P("Papaya.run() may only be invoked from background thread!");
        }
        nativeRun(papayaRestrictions.A00());
    }

    public static final void setCallback(ICallback iCallback) {
        C24750yX.A0G(iCallback, 0);
        nativeSetCallback(iCallback);
    }

    public static final void stop() {
        if (AbstractC165637oT.A1V()) {
            throw AnonymousClass001.A0P("Papaya.stop() may only be invoked from background thread!");
        }
        nativeStop();
    }

    public static final void submitExecutor(String str, String str2) {
        C24750yX.A0I(str, str2);
        nativeSubmitExecutor(str, str2);
    }

    public static final void uninitialize() {
        nativeUninitialize();
    }
}
