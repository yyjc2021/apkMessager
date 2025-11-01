package com.facebook.rsys.callintent.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.simplejni.NativeHolder;
import p000X.AnonymousClass915;
import p000X.C0RU;
import p000X.C187158rI;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class SignalingUserContext {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(16);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        AnonymousClass915.A00();
    }

    public SignalingUserContext(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native SignalingUserContext createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, String str2, String str3, SignalingTransportProxy signalingTransportProxy, OverlayConfigManagerHolder overlayConfigManagerHolder, EnvironmentVariablesProxy environmentVariablesProxy);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SignalingUserContext)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native String getAppId();

    public native String getDeviceId();

    public native EnvironmentVariablesProxy getEnvironmentVariables();

    public native OverlayConfigManagerHolder getOverlayConfigManager();

    public native SignalingTransportProxy getSignalingTransport();

    public native String getUserId();

    public native int hashCode();

    public native String toString();

    public SignalingUserContext(String str, String str2, String str3, SignalingTransportProxy signalingTransportProxy, OverlayConfigManagerHolder overlayConfigManagerHolder, EnvironmentVariablesProxy environmentVariablesProxy) {
        if (str != null) {
            if (str2 != null) {
                if (str3 != null) {
                    if (signalingTransportProxy != null) {
                        if (overlayConfigManagerHolder != null) {
                            this.mNativeHolder = initNativeHolder(str, str2, str3, signalingTransportProxy, overlayConfigManagerHolder, environmentVariablesProxy);
                            return;
                        }
                        C1RM.A00(overlayConfigManagerHolder);
                    } else {
                        C1RM.A00(signalingTransportProxy);
                    }
                } else {
                    C1RM.A00(str3);
                }
            } else {
                C1RM.A00(str2);
            }
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }
}
