package com.facebook.rssignalingtransportplatform.dgw.gen;

import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.rtc.holder.gen.DgwAuth;
import com.facebook.distribgw.rtc.holder.gen.DgwConfig;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C20050pB;
import p000X.MNU;

/* loaded from: classes9.dex */
public abstract class DgwSignalingTransportProxyFactory {

    public final class CProxy extends DgwSignalingTransportProxyFactory {
        static {
            if (MNU.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            C20050pB.loadLibrary("rssignalingtransportplatform_dgw_jni");
            MNU.A00 = true;
        }

        public static native DgwSignalingTransportProxyFactory createFromMcfType(McfReference mcfReference);

        public static native SignalingTransportProxy createProxy(SignalingTransportMessageReceiver signalingTransportMessageReceiver, DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService, DgwConfig dgwConfig, DgwAuth dgwAuth);

        public static native long nativeGetMcfTypeId();
    }
}
