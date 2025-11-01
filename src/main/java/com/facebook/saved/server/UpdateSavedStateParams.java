package com.facebook.saved.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC33001Fhc;
import p000X.C44839L7x;
import p000X.FLO;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class UpdateSavedStateParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(51);
    public FLO A00;
    public Optional A01;
    public Optional A02;
    public Optional A03;
    public Optional A04;
    public Optional A05;
    public Optional A06;
    public ImmutableList A07;
    public String A08;
    public String A09;

    public UpdateSavedStateParams(Parcel parcel) {
        this.A04 = Optional.fromNullable(parcel.readString());
        this.A03 = Optional.fromNullable(parcel.readString());
        this.A01 = Optional.fromNullable(parcel.readString());
        this.A06 = Optional.fromNullable(parcel.readString());
        this.A05 = Optional.fromNullable(parcel.readString());
        this.A00 = (FLO) parcel.readSerializable();
        this.A09 = parcel.readString();
        this.A08 = parcel.readString();
        this.A07 = AbstractC33001Fhc.A00(parcel.createStringArrayList());
        this.A02 = Optional.fromNullable(parcel.readString());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(Parcel parcel, Optional optional) {
        parcel.writeString((String) optional.orNull());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        A00(parcel, this.A04);
        A00(parcel, this.A03);
        A00(parcel, this.A01);
        A00(parcel, this.A06);
        A00(parcel, this.A05);
        parcel.writeSerializable(this.A00);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeStringList(this.A07);
        A00(parcel, this.A02);
    }
}
