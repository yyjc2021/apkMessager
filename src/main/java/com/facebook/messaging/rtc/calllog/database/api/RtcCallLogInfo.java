package com.facebook.messaging.rtc.calllog.database.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class RtcCallLogInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(52);
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04 = 0;
    public long A05;
    public ThreadKey A06;
    public String A07;
    public boolean A08;

    public RtcCallLogInfo(ThreadKey threadKey, String str, int i, int i2, int i3, long j, long j2) {
        Preconditions.checkNotNull(threadKey);
        this.A06 = threadKey;
        Preconditions.checkNotNull(str);
        this.A07 = str;
        this.A02 = i3;
        this.A00 = i;
        this.A01 = i2;
        this.A05 = j2;
        this.A03 = j;
        this.A08 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mLogId", this.A04);
        stringHelper.add("mThreadKey", this.A06);
        stringHelper.add("mMessageId", this.A07);
        stringHelper.add("mCallType", this.A02);
        stringHelper.add("mCallRole", this.A00);
        stringHelper.add("mCallState", this.A01);
        stringHelper.add("mTimestamp", this.A05);
        stringHelper.add("mDuration", this.A03);
        stringHelper.add("mSeenOrPlayed", this.A08);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A04);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A08 ? 1 : 0);
    }
}
