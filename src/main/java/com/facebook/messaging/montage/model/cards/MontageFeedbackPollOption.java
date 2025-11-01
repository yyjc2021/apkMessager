package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableSet;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class MontageFeedbackPollOption implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(2);
    public final int A00;
    public final int A01;
    public final int A02;
    public final ImmutableSet A03;
    public final String A04;

    public MontageFeedbackPollOption(ImmutableSet immutableSet, String str, int i, int i2, int i3) {
        this.A04 = str;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A03 = immutableSet;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeSerializable(this.A03);
    }
}
