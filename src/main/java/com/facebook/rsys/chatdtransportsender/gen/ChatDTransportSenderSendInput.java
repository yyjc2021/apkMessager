package com.facebook.rsys.chatdtransportsender.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import java.util.Arrays;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class ChatDTransportSenderSendInput {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(30);
    public static long sMcfTypeId;
    public final SignalingTransportCallback callbacks;
    public final SignalingTransportCallbackExt extCallbacks;
    public final Long flowId;
    public final Boolean isRetryableMessage;
    public final Map loggingAnnotations;
    public final byte[] message;
    public final String messageId;
    public final String messageType;
    public final String remoteSignalingId;

    public ChatDTransportSenderSendInput(byte[] bArr, Long l, String str, String str2, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, String str3, Boolean bool, Map map) {
        if (bArr == null) {
            C1RM.A00(bArr);
            throw C0RU.createAndThrow();
        }
        this.message = bArr;
        this.flowId = l;
        this.messageId = str;
        this.remoteSignalingId = str2;
        this.callbacks = signalingTransportCallback;
        this.extCallbacks = signalingTransportCallbackExt;
        this.messageType = str3;
        this.isRetryableMessage = bool;
        this.loggingAnnotations = map;
    }

    public static native ChatDTransportSenderSendInput createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChatDTransportSenderSendInput) {
                ChatDTransportSenderSendInput chatDTransportSenderSendInput = (ChatDTransportSenderSendInput) obj;
                if (Arrays.equals(this.message, chatDTransportSenderSendInput.message)) {
                    Long l = this.flowId;
                    Long l2 = chatDTransportSenderSendInput.flowId;
                    if (l != null ? l.equals(l2) : l2 == null) {
                        String str = this.messageId;
                        String str2 = chatDTransportSenderSendInput.messageId;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        String str3 = this.remoteSignalingId;
                        String str4 = chatDTransportSenderSendInput.remoteSignalingId;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        SignalingTransportCallback signalingTransportCallback = this.callbacks;
                        SignalingTransportCallback signalingTransportCallback2 = chatDTransportSenderSendInput.callbacks;
                        if (signalingTransportCallback == null) {
                            if (signalingTransportCallback2 != null) {
                                return false;
                            }
                        } else if (signalingTransportCallback.equals(signalingTransportCallback2)) {
                        }
                        SignalingTransportCallbackExt signalingTransportCallbackExt = this.extCallbacks;
                        SignalingTransportCallbackExt signalingTransportCallbackExt2 = chatDTransportSenderSendInput.extCallbacks;
                        if (signalingTransportCallbackExt == null) {
                            if (signalingTransportCallbackExt2 != null) {
                                return false;
                            }
                        } else if (signalingTransportCallbackExt.equals(signalingTransportCallbackExt2)) {
                        }
                        String str5 = this.messageType;
                        String str6 = chatDTransportSenderSendInput.messageType;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        Boolean bool = this.isRetryableMessage;
                        Boolean bool2 = chatDTransportSenderSendInput.isRetryableMessage;
                        if (bool == null) {
                            if (bool2 != null) {
                                return false;
                            }
                        } else if (bool.equals(bool2)) {
                        }
                        Map map = this.loggingAnnotations;
                        Map map2 = chatDTransportSenderSendInput.loggingAnnotations;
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
        int iHashCode = (((((((((((((((527 + Arrays.hashCode(this.message)) * 31) + AnonymousClass001.A00(this.flowId)) * 31) + C18P.A05(this.messageId)) * 31) + C18P.A05(this.remoteSignalingId)) * 31) + AnonymousClass001.A00(this.callbacks)) * 31) + AnonymousClass001.A00(this.extCallbacks)) * 31) + C18P.A05(this.messageType)) * 31) + AnonymousClass001.A00(this.isRetryableMessage)) * 31;
        Map map = this.loggingAnnotations;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChatDTransportSenderSendInput{message=");
        sbA0k.append(this.message);
        sbA0k.append(",flowId=");
        sbA0k.append(this.flowId);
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
        sbA0k.append(AbstractC93724aA.A00(549));
        sbA0k.append(this.isRetryableMessage);
        sbA0k.append(",loggingAnnotations=");
        return AbstractC165637oT.A0v(this.loggingAnnotations, sbA0k);
    }
}
