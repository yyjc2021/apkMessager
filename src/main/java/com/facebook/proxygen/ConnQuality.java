package com.facebook.proxygen;

import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes11.dex */
public class ConnQuality {
    public final long mCwnd;
    public final long mMss;
    public final long mRtt;
    public final long mRtx;
    public final long mTotalBytesWritten;
    public final long mTotalPackets;
    public final long mTotalPacketsLost;
    public final long mUploadLatency;
    public final long mUpstreamLatency;

    public ConnQuality(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        this.mRtt = j;
        this.mRtx = j2;
        this.mCwnd = j3;
        this.mMss = j4;
        this.mTotalBytesWritten = j5;
        this.mTotalPackets = j6;
        this.mTotalPacketsLost = j7;
        this.mUpstreamLatency = j8;
        this.mUploadLatency = j9;
    }

    public long getCwnd() {
        return this.mCwnd;
    }

    public long getMss() {
        return this.mMss;
    }

    public long getRtt() {
        return this.mRtt;
    }

    public long getRtx() {
        return this.mRtx;
    }

    public long getTotalBytesWritten() {
        return this.mTotalBytesWritten;
    }

    public long getTotalPackets() {
        return this.mTotalPackets;
    }

    public long getTotalPacketsLost() {
        return this.mTotalPacketsLost;
    }

    public long getUploadLatency() {
        return this.mUploadLatency;
    }

    public long getUpstreamLatency() {
        return this.mUpstreamLatency;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{\"rtt\":");
        sbA0k.append(this.mRtt);
        sbA0k.append(",\"rtx\":");
        sbA0k.append(this.mRtx);
        sbA0k.append(",\"cwnd\":");
        sbA0k.append(this.mCwnd);
        sbA0k.append(",\"mss\":");
        sbA0k.append(this.mMss);
        sbA0k.append(",\"tbw\":");
        sbA0k.append(this.mTotalBytesWritten);
        sbA0k.append(",\"tp\":");
        sbA0k.append(this.mTotalPackets);
        sbA0k.append(",\"tpl\":");
        sbA0k.append(this.mTotalPacketsLost);
        sbA0k.append(",\"uplat\":");
        sbA0k.append(this.mUpstreamLatency);
        sbA0k.append(",\"ullat\":");
        sbA0k.append(this.mUploadLatency);
        return C18O.A0n(sbA0k);
    }
}
