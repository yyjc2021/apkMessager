package com.facebook.rsys.callmanager.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.RedactedString;
import com.facebook.rsys.appinfo.gen.AppInfo;
import com.facebook.rsys.audio.gen.AudioPipelineContext;
import com.facebook.rsys.crypto.gen.CryptoContextHolder;
import com.facebook.rsys.filelogging.gen.LargeLogUploadProxy;
import com.facebook.rsys.log.gen.LogPersistenceProxy;
import com.facebook.rsys.logringbuffer.gen.LogRingBufferProxy;
import com.facebook.rsys.odin.gen.OdinPredictor;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;
import com.facebook.rsys.perf.holders.gen.PerfLoggerHolder;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.rsys.turnallocation.gen.TurnAllocationProxy;
import com.facebook.simplejni.NativeHolder;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.util.ArrayList;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.C8UP;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class UserContext {
    public static InterfaceC881448s CONVERTER = new C187028r1(28);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        C8UP.A00();
    }

    public UserContext(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native UserContext createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, RedactedString redactedString, AppInfo appInfo, CryptoContextHolder cryptoContextHolder, SignalingTransportProxy signalingTransportProxy, AudioPipelineContext audioPipelineContext, LogPersistenceProxy logPersistenceProxy, LargeLogUploadProxy largeLogUploadProxy, byte[] bArr, OverlayConfigManagerHolder overlayConfigManagerHolder, TurnAllocationProxy turnAllocationProxy, String str2, ArrayList arrayList, XAnalyticsHolder xAnalyticsHolder, PerfLoggerHolder perfLoggerHolder, OdinPredictor odinPredictor, LogRingBufferProxy logRingBufferProxy);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UserContext)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native AppInfo getAppInfo();

    public native AudioPipelineContext getAudioPipelineContext();

    public native RedactedString getAuthDataAccessToken();

    public native byte[] getCapabilities();

    public native CryptoContextHolder getCryptoContext();

    public native LargeLogUploadProxy getLargeLogUploader();

    public native String getLogDirectory();

    public native LogPersistenceProxy getLogPersister();

    public native LogRingBufferProxy getLogRingBufferProxy();

    public native OdinPredictor getOdinPredictor();

    public native OverlayConfigManagerHolder getOverlayConfigManager();

    public native PerfLoggerHolder getPerfLogger();

    public native SignalingTransportProxy getSignalingTransport();

    public native XAnalyticsHolder getStructuredlogger();

    @Deprecated
    public native ArrayList getSupportedCodecs();

    public native TurnAllocationProxy getTurnAllocationProxy();

    public native String getUserId();

    public native int hashCode();

    public native String toString();

    public UserContext(String str, RedactedString redactedString, AppInfo appInfo, CryptoContextHolder cryptoContextHolder, SignalingTransportProxy signalingTransportProxy, AudioPipelineContext audioPipelineContext, LogPersistenceProxy logPersistenceProxy, LargeLogUploadProxy largeLogUploadProxy, byte[] bArr, OverlayConfigManagerHolder overlayConfigManagerHolder, TurnAllocationProxy turnAllocationProxy, String str2, ArrayList arrayList, XAnalyticsHolder xAnalyticsHolder, PerfLoggerHolder perfLoggerHolder, OdinPredictor odinPredictor, LogRingBufferProxy logRingBufferProxy) {
        if (str == null) {
            C1RM.A00(str);
        } else if (appInfo == null) {
            C1RM.A00(appInfo);
        } else if (logPersistenceProxy == null) {
            C1RM.A00(logPersistenceProxy);
        } else if (overlayConfigManagerHolder == null) {
            C1RM.A00(overlayConfigManagerHolder);
        } else if (turnAllocationProxy == null) {
            C1RM.A00(turnAllocationProxy);
        } else {
            if (xAnalyticsHolder != null) {
                this.mNativeHolder = initNativeHolder(str, redactedString, appInfo, cryptoContextHolder, signalingTransportProxy, audioPipelineContext, logPersistenceProxy, largeLogUploadProxy, bArr, overlayConfigManagerHolder, turnAllocationProxy, str2, arrayList, xAnalyticsHolder, perfLoggerHolder, odinPredictor, logRingBufferProxy);
                return;
            }
            C1RM.A00(xAnalyticsHolder);
        }
        throw C0RU.createAndThrow();
    }
}
