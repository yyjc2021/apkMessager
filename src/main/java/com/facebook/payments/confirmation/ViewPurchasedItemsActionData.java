package com.facebook.payments.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class ViewPurchasedItemsActionData implements Parcelable, PostPurchaseActionSpec$PostPurchaseActionData {
    public static final Parcelable.Creator CREATOR = L8J.A00(96);
    public int A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ViewPurchasedItemsActionData) && this.A00 == ((ViewPurchasedItemsActionData) obj).A00);
    }

    public int hashCode() {
        return this.A00 + 31;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
    }
}
