package com.facebook.proxygen;

import p000X.AnonymousClass001;

/* loaded from: classes11.dex */
public class MQTTClientError {
    public int mConnAckCode;
    public String mErrMsg;
    public MQTTErrorType mErrType;

    public enum MQTTErrorType {
        PARSE_ERROR,
        TRANSPORT_CONNECT_ERROR,
        MQTT_CONNECT_ERROR,
        CONNECTION_CLOSED,
        READ_ERROR,
        WRITE_ERROR,
        EOF,
        PING_TIMEOUT,
        DISCONNECT,
        COMPRESSION_ERROR,
        STOPPED_BEFORE_MQTT_CONNECT,
        UNKNOWN
    }

    public MQTTClientError(MQTTErrorType mQTTErrorType, String str) {
        this.mErrType = mQTTErrorType;
        this.mErrMsg = str;
    }

    public int getConnAckCode() {
        return this.mConnAckCode;
    }

    public String getMessage() {
        return this.mErrMsg;
    }

    public MQTTErrorType getType() {
        return this.mErrType;
    }

    public void setConnAckCode(int i) {
        this.mConnAckCode = i;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = this.mConnAckCode;
        if (i != 0) {
            sbA0k.append("conAckCode=");
            sbA0k.append(i);
        }
        sbA0k.append("errType=");
        sbA0k.append(this.mErrType.name());
        sbA0k.append("errMsg=");
        return AnonymousClass001.A0e(this.mErrMsg, sbA0k);
    }
}
