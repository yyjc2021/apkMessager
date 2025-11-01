package com.meta.cal;

import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public final class AudioSessionInfo {
    public final Double confidenceScoreLogP;
    public final String error;
    public final String languageId;
    public final AudioSessionResult result;
    public final String shortwaveId;

    public AudioSessionInfo(String str, String str2, AudioSessionResult audioSessionResult, Double d, String str3) {
        this.languageId = str;
        this.error = str2;
        this.result = audioSessionResult;
        this.confidenceScoreLogP = d;
        this.shortwaveId = str3;
    }

    public Double getConfidenceScoreLogP() {
        return this.confidenceScoreLogP;
    }

    public String getError() {
        return this.error;
    }

    public String getLanguageId() {
        return this.languageId;
    }

    public AudioSessionResult getResult() {
        return this.result;
    }

    public String getShortwaveId() {
        return this.shortwaveId;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioSessionInfo{languageId=");
        sbA0k.append(this.languageId);
        sbA0k.append(",error=");
        sbA0k.append(this.error);
        sbA0k.append(",result=");
        sbA0k.append(this.result);
        sbA0k.append(",confidenceScoreLogP=");
        sbA0k.append(this.confidenceScoreLogP);
        sbA0k.append(",shortwaveId=");
        return AbstractC165647oU.A0b(this.shortwaveId, sbA0k);
    }
}
