package com.facebook.messaging.model.folders;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class FolderCounts implements Parcelable {
    public static final FolderCounts A03 = new FolderCounts(0, 0, 0);
    public static final Parcelable.Creator CREATOR = new C61592qo(31);
    public final int A00;
    public final int A01;
    public final long A02;

    @NeverInline
    public FolderCounts(Parcel parcel) {
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A02 = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("unseen", this.A01);
        stringHelper.add("unread", this.A00);
        stringHelper.add("lastSeenTime", this.A02);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeLong(this.A02);
    }

    public FolderCounts(int i, int i2, long j) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = j;
    }
}
