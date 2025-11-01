package com.facebook.pando.primaryexecution.tigongraphstore;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.jni.HybridData;
import com.facebook.pando.PandoParseConfig;
import com.facebook.pando.PandoPrimaryExecution;
import com.facebook.pando.primaryexecution.tigon.PandoTigonConfig;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.util.concurrent.Executor;
import p000X.C20050pB;
import p000X.C47285MfY;

/* loaded from: classes9.dex */
public final class PandoTigonGraphStoreService extends PandoPrimaryExecution {
    public static final C47285MfY Companion = new C47285MfY();

    static {
        C20050pB.loadLibrary("pando-client-tigongraphstore-jni");
    }

    public static final native HybridData initHybridData(String str, TigonServiceHolder tigonServiceHolder, Executor executor, GraphServiceAsset graphServiceAsset, PandoParseConfig pandoParseConfig, PandoTigonConfig pandoTigonConfig);
}
