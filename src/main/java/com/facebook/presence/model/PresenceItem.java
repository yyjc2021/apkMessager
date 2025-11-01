package com.facebook.presence.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import com.google.common.base.MoreObjects;
import p000X.AbstractC93744aC;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C51T;

/* loaded from: classes4.dex */
public final class PresenceItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(74);
    public final int A00;
    public final long A01;
    public final UserKey A02;
    public final Long A03;
    public final Long A04;
    public final Long A05;
    public final String A06;
    public final boolean A07;

    public PresenceItem(Parcel parcel) {
        this.A02 = (UserKey) C18O.A07(parcel, UserKey.class);
        this.A07 = C51T.A0L(parcel);
        this.A01 = parcel.readLong();
        this.A00 = parcel.readInt();
        this.A03 = (Long) AbstractC93744aC.A0d(parcel, Long.class);
        this.A04 = (Long) AbstractC93744aC.A0d(parcel, Long.class);
        this.A05 = (Long) AbstractC93744aC.A0d(parcel, Long.class);
        this.A06 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("user", this.A02);
        stringHelper.add("active", this.A07);
        stringHelper.add("last active", this.A01);
        stringHelper.add("active client bits", this.A00);
        stringHelper.add("all capability bits", this.A03);
        stringHelper.add("aloha proxy user Id", this.A04);
        stringHelper.add("correlation id", this.A05);
        stringHelper.add("publish id", this.A06);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeValue(this.A03);
        parcel.writeValue(this.A04);
        parcel.writeValue(this.A05);
        parcel.writeString(this.A06);
    }

    public PresenceItem(UserKey userKey, Long l, Long l2, Long l3, String str, int i, long j, boolean z) {
        this.A02 = userKey;
        this.A07 = z;
        this.A01 = j;
        this.A00 = i;
        this.A03 = l;
        this.A04 = l2;
        this.A05 = l3;
        this.A06 = str;
    }
}
