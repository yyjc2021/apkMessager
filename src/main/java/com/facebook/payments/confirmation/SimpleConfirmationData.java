package com.facebook.payments.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableSet;
import p000X.C51T;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class SimpleConfirmationData implements ConfirmationData {
    public static final Parcelable.Creator CREATOR = L8J.A00(94);
    public ConfirmationCommonParams A00;
    public ImmutableSet A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0K(parcel, this.A01);
        parcel.writeParcelable(null, i);
        parcel.writeParcelable(this.A00, i);
    }
}
