package com.facebook.video.heroplayer.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C50923Oh5;
import p000X.C51248OoS;
import p000X.EnumC132206Jy;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PrefetchTaskDataFetchCompletedEvent extends C50923Oh5 implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(93);
    public static final long serialVersionUID = 8765432109876543210L;
    public String mBytesCalculationOrigin;
    public long mDurationPrefetchedMs;
    public String mIsFollowupPrefetch;
    public long mNetworkBytesPrefetched;
    public String mStreamType;
    public long mTotalBytesPrefetched;
    public String mVideoId;

    public PrefetchTaskDataFetchCompletedEvent(String str, String str2, String str3, String str4, long j, long j2, long j3) {
        super(EnumC132206Jy.A0W);
        this.mVideoId = str;
        this.mIsFollowupPrefetch = str2;
        this.mStreamType = str3;
        this.mTotalBytesPrefetched = j;
        this.mNetworkBytesPrefetched = j2;
        this.mDurationPrefetchedMs = j3;
        this.mBytesCalculationOrigin = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mVideoId);
        parcel.writeString(this.mIsFollowupPrefetch);
        parcel.writeString(this.mStreamType);
        parcel.writeLong(this.mTotalBytesPrefetched);
        parcel.writeLong(this.mNetworkBytesPrefetched);
        parcel.writeLong(this.mDurationPrefetchedMs);
        parcel.writeString(this.mBytesCalculationOrigin);
    }
}
