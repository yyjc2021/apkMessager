package com.facebook.messaging.business.search.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.Name;
import com.facebook.user.profilepic.PicSquare;
import p000X.C24750yX;
import p000X.EnumC32446FKo;

/* loaded from: classes7.dex */
public abstract class PlatformSearchData implements Parcelable {
    public EnumC32446FKo A00;
    public Name A01;
    public PicSquare A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeSerializable(this.A00);
        parcel.writeString(this.A03);
    }
}
