package com.facebook.rsys.outgoingcallconfig.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.gen.PregenerateSdp;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.transport.gen.SignalingProtocolParams;
import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18M;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class OutgoingCallConfig {
    public static InterfaceC881448s CONVERTER = new C187028r1(60);
    public static long sMcfTypeId;
    public final boolean acceptRemoteVideoEnabled;
    public final String appId;
    public final CallContext callContext;
    public final OverlayConfigLayerInterface callLevelOverlayConfigLayer;
    public final int cryptoE2eeMode;
    public final ArrayList initialDataMessages;
    public final int joinMode;
    public final String localCallId;
    public final PregenerateSdp pregeneratedSdpManager;
    public final ArrayList pregeneratedStateSyncMessages;
    public final int signalingProtocol;
    public final SignalingProtocolParams signalingProtocolParams;
    public final boolean startWithAudio;
    public final boolean startWithVideo;
    public final String trigger;
    public final ArrayList userIDsToRing;

    public OutgoingCallConfig(String str, String str2, CallContext callContext, ArrayList arrayList, boolean z, boolean z2, boolean z3, String str3, ArrayList arrayList2, int i, int i2, int i3, OverlayConfigLayerInterface overlayConfigLayerInterface, PregenerateSdp pregenerateSdp, ArrayList arrayList3, SignalingProtocolParams signalingProtocolParams) {
        C1RM.A00(str2);
        C1RM.A00(callContext);
        AbstractC165627oS.A1S(arrayList, z);
        AbstractC165627oS.A1S(Boolean.valueOf(z2), z3);
        AbstractC165627oS.A1Q(str3, i);
        AbstractC165627oS.A1Q(Integer.valueOf(i2), i3);
        this.localCallId = str;
        this.appId = str2;
        this.callContext = callContext;
        this.userIDsToRing = arrayList;
        this.startWithAudio = z;
        this.startWithVideo = z2;
        this.acceptRemoteVideoEnabled = z3;
        this.trigger = str3;
        this.initialDataMessages = arrayList2;
        this.cryptoE2eeMode = i;
        this.joinMode = i2;
        this.signalingProtocol = i3;
        this.callLevelOverlayConfigLayer = overlayConfigLayerInterface;
        this.pregeneratedSdpManager = pregenerateSdp;
        this.pregeneratedStateSyncMessages = arrayList3;
        this.signalingProtocolParams = signalingProtocolParams;
    }

    public static native OutgoingCallConfig createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof OutgoingCallConfig) {
                OutgoingCallConfig outgoingCallConfig = (OutgoingCallConfig) obj;
                String str = this.localCallId;
                String str2 = outgoingCallConfig.localCallId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    if (this.appId.equals(outgoingCallConfig.appId) && this.callContext.equals(outgoingCallConfig.callContext) && this.userIDsToRing.equals(outgoingCallConfig.userIDsToRing) && this.startWithAudio == outgoingCallConfig.startWithAudio && this.startWithVideo == outgoingCallConfig.startWithVideo && this.acceptRemoteVideoEnabled == outgoingCallConfig.acceptRemoteVideoEnabled && this.trigger.equals(outgoingCallConfig.trigger)) {
                        ArrayList arrayList = this.initialDataMessages;
                        ArrayList arrayList2 = outgoingCallConfig.initialDataMessages;
                        if (arrayList == null) {
                            if (arrayList2 != null) {
                                return false;
                            }
                        } else if (arrayList.equals(arrayList2)) {
                        }
                        if (this.cryptoE2eeMode == outgoingCallConfig.cryptoE2eeMode && this.joinMode == outgoingCallConfig.joinMode && this.signalingProtocol == outgoingCallConfig.signalingProtocol) {
                            OverlayConfigLayerInterface overlayConfigLayerInterface = this.callLevelOverlayConfigLayer;
                            OverlayConfigLayerInterface overlayConfigLayerInterface2 = outgoingCallConfig.callLevelOverlayConfigLayer;
                            if (overlayConfigLayerInterface == null) {
                                if (overlayConfigLayerInterface2 != null) {
                                    return false;
                                }
                            } else if (overlayConfigLayerInterface.equals(overlayConfigLayerInterface2)) {
                            }
                            PregenerateSdp pregenerateSdp = this.pregeneratedSdpManager;
                            PregenerateSdp pregenerateSdp2 = outgoingCallConfig.pregeneratedSdpManager;
                            if (pregenerateSdp == null) {
                                if (pregenerateSdp2 != null) {
                                    return false;
                                }
                            } else if (pregenerateSdp.equals(pregenerateSdp2)) {
                            }
                            ArrayList arrayList3 = this.pregeneratedStateSyncMessages;
                            ArrayList arrayList4 = outgoingCallConfig.pregeneratedStateSyncMessages;
                            if (arrayList3 == null) {
                                if (arrayList4 != null) {
                                    return false;
                                }
                            } else if (arrayList3.equals(arrayList4)) {
                            }
                            SignalingProtocolParams signalingProtocolParams = this.signalingProtocolParams;
                            SignalingProtocolParams signalingProtocolParams2 = outgoingCallConfig.signalingProtocolParams;
                            if (signalingProtocolParams == null) {
                                if (signalingProtocolParams2 != null) {
                                    return false;
                                }
                            } else if (signalingProtocolParams.equals(signalingProtocolParams2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((AnonymousClass001.A04(this.trigger, (((((AnonymousClass002.A03(this.userIDsToRing, AnonymousClass002.A03(this.callContext, AnonymousClass001.A04(this.appId, (527 + C18P.A05(this.localCallId)) * 31))) + (this.startWithAudio ? 1 : 0)) * 31) + (this.startWithVideo ? 1 : 0)) * 31) + (this.acceptRemoteVideoEnabled ? 1 : 0)) * 31) + AnonymousClass001.A00(this.initialDataMessages)) * 31) + this.cryptoE2eeMode) * 31) + this.joinMode) * 31) + this.signalingProtocol) * 31) + AnonymousClass001.A00(this.callLevelOverlayConfigLayer)) * 31) + AnonymousClass001.A00(this.pregeneratedSdpManager)) * 31) + AnonymousClass001.A00(this.pregeneratedStateSyncMessages)) * 31) + AbstractC93734aB.A02(this.signalingProtocolParams);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OutgoingCallConfig{localCallId=");
        sbA0k.append(this.localCallId);
        sbA0k.append(",appId=");
        sbA0k.append(this.appId);
        sbA0k.append(",callContext=");
        sbA0k.append(this.callContext);
        sbA0k.append(",userIDsToRing=");
        sbA0k.append(this.userIDsToRing);
        sbA0k.append(",startWithAudio=");
        sbA0k.append(this.startWithAudio);
        sbA0k.append(",startWithVideo=");
        sbA0k.append(this.startWithVideo);
        sbA0k.append(C18M.A00(654));
        sbA0k.append(this.acceptRemoteVideoEnabled);
        sbA0k.append(",trigger=");
        sbA0k.append(this.trigger);
        sbA0k.append(C18M.A00(655));
        sbA0k.append(this.initialDataMessages);
        sbA0k.append(",cryptoE2eeMode=");
        sbA0k.append(this.cryptoE2eeMode);
        sbA0k.append(",joinMode=");
        sbA0k.append(this.joinMode);
        sbA0k.append(",signalingProtocol=");
        sbA0k.append(this.signalingProtocol);
        sbA0k.append(",callLevelOverlayConfigLayer=");
        sbA0k.append(this.callLevelOverlayConfigLayer);
        sbA0k.append(",pregeneratedSdpManager=");
        sbA0k.append(this.pregeneratedSdpManager);
        sbA0k.append(",pregeneratedStateSyncMessages=");
        sbA0k.append(this.pregeneratedStateSyncMessages);
        sbA0k.append(",signalingProtocolParams=");
        return AbstractC165637oT.A0v(this.signalingProtocolParams, sbA0k);
    }
}
