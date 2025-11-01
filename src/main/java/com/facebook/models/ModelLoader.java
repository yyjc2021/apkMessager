package com.facebook.models;

import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.models.interfaces.ManifestLoaderBase;
import com.facebook.models.interfaces.ModelLoaderBase;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.xanalytics.XAnalyticsHolder;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashSet;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1CO;
import p000X.C20050pB;
import p000X.C49631Nrr;
import p000X.C5X8;
import p000X.InterfaceC163797l3;
import p000X.InterfaceC873644t;

/* loaded from: classes4.dex */
public class ModelLoader extends ModelLoaderBase {
    public static final Class TAG = ModelLoader.class;

    static {
        C20050pB.loadLibrary("models-core");
    }

    public ModelLoader(InterfaceC873644t interfaceC873644t, TigonServiceHolder tigonServiceHolder, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, ManifestLoaderBase manifestLoaderBase, InterfaceC163797l3 interfaceC163797l3, String str) {
        super(initHybridWithCppManifestLoader(interfaceC873644t.BP9(), tigonServiceHolder, androidAsyncExecutorFactory, manifestLoaderBase, new VoltronModuleLoaderProxy(interfaceC163797l3), str, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340555073394131L)));
    }

    public static native HybridData initHybridWithCppManifestLoader(XAnalyticsHolder xAnalyticsHolder, TigonServiceHolder tigonServiceHolder, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, ManifestLoaderBase manifestLoaderBase, VoltronModuleLoaderProxy voltronModuleLoaderProxy, String str, boolean z);

    public static native HybridData initHybridWithGraphAPIManifestLoader(XAnalyticsHolder xAnalyticsHolder, TigonServiceHolder tigonServiceHolder, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, VoltronModuleLoaderProxy voltronModuleLoaderProxy, String str, String str2, String str3, boolean z);

    public static native HybridData initHybridWithJavaManifestLoader(XAnalyticsHolder xAnalyticsHolder, TigonServiceHolder tigonServiceHolder, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, ManifestLoaderProxy manifestLoaderProxy, VoltronModuleLoaderProxy voltronModuleLoaderProxy, String str, boolean z);

    private native void load(String str, long j, Set set, ModelLoaderCallbacks modelLoaderCallbacks);

    private native void loadPersonalized(String str, long j, ModelLoaderCallbacks modelLoaderCallbacks);

    private native boolean removePersonalizedNative(String str, long j);

    @Override // com.facebook.models.interfaces.ModelLoaderBase
    public ListenableFuture load(String str) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        SettableFuture settableFutureA0f = C18N.A0f();
        load(str, -1L, hashSetA0x, new C5X8(this, settableFutureA0f));
        return settableFutureA0f;
    }

    @Override // com.facebook.models.interfaces.ModelLoaderBase
    public ListenableFuture loadPersonalized(String str, Long l) {
        SettableFuture settableFutureA0f = C18N.A0f();
        loadPersonalized(str, l.longValue(), new C49631Nrr(this, settableFutureA0f));
        return settableFutureA0f;
    }

    @Override // com.facebook.models.interfaces.ModelLoaderBase
    public boolean removePersonalized(String str, Long l) {
        return removePersonalizedNative(str, l.longValue());
    }

    @Override // com.facebook.models.interfaces.ModelLoaderBase
    public ListenableFuture load(String str, long j) {
        if (j < 0) {
            SettableFuture settableFutureA0f = C18N.A0f();
            settableFutureA0f.setException(AnonymousClass001.A0H("Invalid version"));
            return settableFutureA0f;
        }
        HashSet hashSet = new HashSet();
        SettableFuture settableFuture = new SettableFuture();
        load(str, j, hashSet, new C5X8(this, settableFuture));
        return settableFuture;
    }
}
