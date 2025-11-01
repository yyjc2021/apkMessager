package com.facebook.messaging.analytics.reliability;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.Serializable;
import p000X.C0RG;
import p000X.Fhs;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo implements Serializable {
    public String cameraMode;
    public String cameraPosition;
    public int downsizedHeight;
    public int downsizedWidth;
    public String entryPoint;
    public String exceptionInfo;
    public boolean isSendByServer;
    public boolean isTwoPhase;
    public long mediaDurationMs;
    public String mediaFbId;
    public String mediaSource;
    public String mediaType;
    public String messageType;
    public String mimeType;
    public int numberOfSubAttachments;
    public int originalHeight;
    public int originalVideoBitrate;
    public int originalWidth;
    public String parentMessageId;
    public String photoQualityOption;
    public int preparationAttempts;
    public String sendSource;
    public int sizeInBytesOfSubAttachments;
    public int sizeInBytesOriginally;
    public long startTimestamp;
    public String stickerId;
    public String threadKey;
    public String threadType;
    public int transcodedBitrate;
    public int mqttAttempts = 0;
    public int graphAttempts = 0;
    public int numOfFailure = 0;
    public String outcome = Fhs.A00(C0RG.A00);

    public AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo(ThreadKey threadKey, String str, String str2, long j) {
        this.preparationAttempts = -1;
        this.startTimestamp = j;
        this.messageType = str;
        this.threadType = threadKey != null ? threadKey.A06.toString() : null;
        this.threadKey = threadKey != null ? threadKey.A0z() : null;
        this.stickerId = str2;
        this.preparationAttempts = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
