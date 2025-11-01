package com.facebook.graphql.modelutil.parcel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public final class ModelParcelHelper$LazyHolder implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(94);
    public int A00;
    public Parcelable A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.A00;
        parcel.writeInt(i2);
        Preconditions.checkState(AnonymousClass001.A1P(i2, 2));
        parcel.writeParcelable(this.A01, 0);
    }
}
