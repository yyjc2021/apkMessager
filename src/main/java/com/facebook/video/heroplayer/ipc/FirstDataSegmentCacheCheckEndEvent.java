package com.facebook.video.heroplayer.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93724aA;
import p000X.C50923Oh5;
import p000X.C51248OoS;
import p000X.EnumC139586g8;

/* loaded from: classes10.dex */
public final class FirstDataSegmentCacheCheckEndEvent extends C50923Oh5 implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(90);
    public EnumC139586g8 cacheType;
    public long playerId;
    public long readByteLength;
    public long requestLength;
    public long startPos;
    public int streamType;
    public String videoId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return AbstractC10760Rg.A15(AbstractC10760Rg.A0Z("videoId=", this.videoId), AbstractC10760Rg.A0W(", playerId=", this.playerId), AbstractC10760Rg.A0V(AbstractC93724aA.A00(107), this.streamType), AbstractC10760Rg.A0Z(AbstractC93724aA.A00(517), this.cacheType.mName), AbstractC10760Rg.A0W(", startPos=", this.startPos), AbstractC10760Rg.A0W(", requestLength=", this.requestLength), AbstractC10760Rg.A0W(", readByteLength=", this.readByteLength));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.videoId);
        parcel.writeLong(this.playerId);
        parcel.writeInt(this.streamType);
        parcel.writeValue(this.cacheType);
        parcel.writeLong(this.startPos);
        parcel.writeLong(this.requestLength);
        parcel.writeLong(this.readByteLength);
    }
}
