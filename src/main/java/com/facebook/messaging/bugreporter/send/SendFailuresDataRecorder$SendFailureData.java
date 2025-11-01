package com.facebook.messaging.bugreporter.send;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class SendFailuresDataRecorder$SendFailureData implements Serializable {
    public String errorDetail;
    public String errorMessage;
    public int errorNumber;
    public long errorTimestamp;
    public String errorType;
    public String offlineThreadingId;
    public String originalException;
    public String sendChannel;
    public String threadKey;
}
