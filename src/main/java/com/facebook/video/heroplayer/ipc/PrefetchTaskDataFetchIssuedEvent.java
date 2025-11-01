package com.facebook.video.heroplayer.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C50923Oh5;
import p000X.C51248OoS;
import p000X.EnumC132206Jy;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PrefetchTaskDataFetchIssuedEvent extends C50923Oh5 implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(94);
    public static final long serialVersionUID = 7839888635267517754L;
    public String mIsFollowupPrefetch;
    public String mStreamType;
    public String mVideoId;

    public PrefetchTaskDataFetchIssuedEvent(String str, String str2, String str3) {
        super(EnumC132206Jy.A0X);
        this.mVideoId = str;
        this.mIsFollowupPrefetch = str2;
        this.mStreamType = str3;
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
    }
}
