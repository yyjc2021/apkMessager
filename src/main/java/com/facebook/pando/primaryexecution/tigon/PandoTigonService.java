package com.facebook.pando.primaryexecution.tigon;

import com.facebook.jni.HybridData;
import com.facebook.pando.PandoBuildConfigFlatbufferAssetReaderJNI;
import com.facebook.pando.PandoParseConfig;
import com.facebook.pando.PandoPrimaryExecution;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.util.concurrent.Executor;
import p000X.C20050pB;
import p000X.C47284MfX;

/* loaded from: classes9.dex */
public abstract class PandoTigonService extends PandoPrimaryExecution {
    public static final C47284MfX Companion = new C47284MfX();

    static {
        C20050pB.loadLibrary("pando-client-tigon-jni");
    }

    public static final native HybridData initHybridData(String str, TigonServiceHolder tigonServiceHolder, Executor executor, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI, PandoParseConfig pandoParseConfig, PandoTigonConfig pandoTigonConfig, boolean z);
}
