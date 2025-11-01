package com.facebook.rsys.clienttransportmonitor.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8OZ;

/* loaded from: classes5.dex */
public abstract class ClientTransportMonitorFeatureFactory {

    public final class CProxy extends ClientTransportMonitorFeatureFactory {
        static {
            C8OZ.A00();
        }

        public static native FeatureHolder create(ClientTransportMonitorProxy clientTransportMonitorProxy);

        public static native ClientTransportMonitorFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
