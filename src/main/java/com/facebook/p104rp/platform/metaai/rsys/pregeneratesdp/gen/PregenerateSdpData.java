package com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.gen;

import p000X.AbstractC22363AkO;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class PregenerateSdpData {
    public final String audioTrack;
    public final String sdpString;
    public final String signalingId;
    public final String transactionId;
    public final String videoTrack;

    public PregenerateSdpData(String str, String str2, String str3, String str4, String str5) {
        AbstractC22363AkO.A1U(str, str2, str3, str4);
        C24750yX.A0G(str5, 5);
        this.signalingId = str;
        this.transactionId = str2;
        this.sdpString = str3;
        this.audioTrack = str4;
        this.videoTrack = str5;
    }

    public final String getAudioTrack() {
        return this.audioTrack;
    }

    public final String getSdpString() {
        return this.sdpString;
    }

    public final String getSignalingId() {
        return this.signalingId;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public final String getVideoTrack() {
        return this.videoTrack;
    }
}
