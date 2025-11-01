package com.facebook.video.common.livestreaming;

import p000X.AbstractC18280lx;
import p000X.AbstractC22361AkM;
import p000X.AnonymousClass001;

/* loaded from: classes8.dex */
public class LiveStreamingError {
    public final String description;
    public final String domain;
    public final int errorCode;
    public final String fullDescription;
    public final LiveStreamingError innerError;
    public final boolean isConnectivityLost;
    public final boolean isRecoverable;
    public final boolean isStreamTerminated;
    public final String preCheckBlockReason;
    public final String reason;

    public LiveStreamingError(int i, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, String str5) {
        AbstractC22361AkM.A0y(3, str2, str3, str4);
        this.errorCode = i;
        this.domain = str;
        this.reason = str2;
        this.description = str3;
        this.fullDescription = str4;
        this.isRecoverable = z;
        this.isConnectivityLost = z2;
        this.isStreamTerminated = z3;
        this.preCheckBlockReason = str5;
        this.innerError = null;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n        Error:");
        sbA0k.append(this.errorCode);
        sbA0k.append(", \n        Domain:");
        sbA0k.append(this.domain);
        sbA0k.append(", \n        Reason:");
        sbA0k.append(this.reason);
        sbA0k.append(", \n        Description:");
        sbA0k.append(this.description);
        sbA0k.append(", \n        Full Description:");
        sbA0k.append(this.fullDescription);
        sbA0k.append(", \n        isTransient:");
        sbA0k.append(this.isRecoverable);
        sbA0k.append(", \n        isConnectionLost:");
        sbA0k.append(this.isConnectivityLost);
        sbA0k.append(", \n        isStreamTerminated:");
        sbA0k.append(this.isStreamTerminated);
        String strA0m = AbstractC18280lx.A0m(AnonymousClass001.A0e("\n        ", sbA0k));
        LiveStreamingError liveStreamingError = this.innerError;
        if (liveStreamingError != null) {
            liveStreamingError.toString();
        }
        return strA0m;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveStreamingError(int i, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3) {
        this(i, str, str2, str3, str4, z, z2, z3, null);
        AbstractC22361AkM.A0y(3, str2, str3, str4);
    }
}
