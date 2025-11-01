package com.facebook.rsys.chatdtransportsender.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import java.util.Arrays;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187158rI;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class ChatDPublishDataContainer {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(22);
    public static long sMcfTypeId;
    public final Map additionalAnnotations;
    public final SignalingTransportCallback callbacks;
    public final byte[] data;
    public final SignalingTransportCallbackExt extCallbacks;
    public final Long flowId;
    public final Boolean isMessageRetryable;
    public final String messageId;
    public final String messageType;
    public final String remoteSignalingId;
    public final McfReference sender;
    public final String traceId;

    public ChatDPublishDataContainer(McfReference mcfReference, byte[] bArr, Long l, String str, String str2, String str3, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, String str4, Boolean bool, Map map) {
        if (mcfReference == null) {
            C1RM.A00(mcfReference);
        } else {
            if (bArr != null) {
                this.sender = mcfReference;
                this.data = bArr;
                this.flowId = l;
                this.traceId = str;
                this.messageId = str2;
                this.remoteSignalingId = str3;
                this.callbacks = signalingTransportCallback;
                this.extCallbacks = signalingTransportCallbackExt;
                this.messageType = str4;
                this.isMessageRetryable = bool;
                this.additionalAnnotations = map;
                return;
            }
            C1RM.A00(bArr);
        }
        throw C0RU.createAndThrow();
    }

    public static native ChatDPublishDataContainer createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChatDPublishDataContainer) {
                ChatDPublishDataContainer chatDPublishDataContainer = (ChatDPublishDataContainer) obj;
                if (this.sender.equals(chatDPublishDataContainer.sender) && Arrays.equals(this.data, chatDPublishDataContainer.data)) {
                    Long l = this.flowId;
                    Long l2 = chatDPublishDataContainer.flowId;
                    if (l != null ? l.equals(l2) : l2 == null) {
                        String str = this.traceId;
                        String str2 = chatDPublishDataContainer.traceId;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        String str3 = this.messageId;
                        String str4 = chatDPublishDataContainer.messageId;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.remoteSignalingId;
                        String str6 = chatDPublishDataContainer.remoteSignalingId;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        SignalingTransportCallback signalingTransportCallback = this.callbacks;
                        SignalingTransportCallback signalingTransportCallback2 = chatDPublishDataContainer.callbacks;
                        if (signalingTransportCallback == null) {
                            if (signalingTransportCallback2 != null) {
                                return false;
                            }
                        } else if (signalingTransportCallback.equals(signalingTransportCallback2)) {
                        }
                        SignalingTransportCallbackExt signalingTransportCallbackExt = this.extCallbacks;
                        SignalingTransportCallbackExt signalingTransportCallbackExt2 = chatDPublishDataContainer.extCallbacks;
                        if (signalingTransportCallbackExt == null) {
                            if (signalingTransportCallbackExt2 != null) {
                                return false;
                            }
                        } else if (signalingTransportCallbackExt.equals(signalingTransportCallbackExt2)) {
                        }
                        String str7 = this.messageType;
                        String str8 = chatDPublishDataContainer.messageType;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        Boolean bool = this.isMessageRetryable;
                        Boolean bool2 = chatDPublishDataContainer.isMessageRetryable;
                        if (bool == null) {
                            if (bool2 != null) {
                                return false;
                            }
                        } else if (bool.equals(bool2)) {
                        }
                        Map map = this.additionalAnnotations;
                        Map map2 = chatDPublishDataContainer.additionalAnnotations;
                        if (map == null) {
                            if (map2 != null) {
                                return false;
                            }
                        } else if (map.equals(map2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((((((((((((((((AnonymousClass002.A03(this.sender, 527) + Arrays.hashCode(this.data)) * 31) + AnonymousClass001.A00(this.flowId)) * 31) + C18P.A05(this.traceId)) * 31) + C18P.A05(this.messageId)) * 31) + C18P.A05(this.remoteSignalingId)) * 31) + AnonymousClass001.A00(this.callbacks)) * 31) + AnonymousClass001.A00(this.extCallbacks)) * 31) + C18P.A05(this.messageType)) * 31) + AnonymousClass001.A00(this.isMessageRetryable)) * 31;
        Map map = this.additionalAnnotations;
        return iA03 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChatDPublishDataContainer{sender=");
        sbA0k.append(this.sender);
        sbA0k.append(",data=");
        sbA0k.append(this.data);
        sbA0k.append(",flowId=");
        sbA0k.append(this.flowId);
        sbA0k.append(",traceId=");
        sbA0k.append(this.traceId);
        sbA0k.append(",messageId=");
        sbA0k.append(this.messageId);
        sbA0k.append(",remoteSignalingId=");
        sbA0k.append(this.remoteSignalingId);
        sbA0k.append(",callbacks=");
        sbA0k.append(this.callbacks);
        sbA0k.append(",extCallbacks=");
        sbA0k.append(this.extCallbacks);
        sbA0k.append(",messageType=");
        sbA0k.append(this.messageType);
        sbA0k.append(",isMessageRetryable=");
        sbA0k.append(this.isMessageRetryable);
        sbA0k.append(",additionalAnnotations=");
        return AbstractC165637oT.A0v(this.additionalAnnotations, sbA0k);
    }
}
