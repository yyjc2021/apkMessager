package com.facebook.rsys.connectfunnel.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C20050pB;
import p000X.C8OQ;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class ConnectFunnelFeatureFactory {

    public final class CProxy extends ConnectFunnelFeatureFactory {
        static {
            if (C8OQ.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsysconnectfunneljniStaging");
            } else {
                C20050pB.loadLibrary("rsysconnectfunneljniLatest");
            }
            C8OQ.A00 = true;
        }

        public static native FeatureHolder create(ConnectFunnelProxy connectFunnelProxy, boolean z);

        public static native ConnectFunnelFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
