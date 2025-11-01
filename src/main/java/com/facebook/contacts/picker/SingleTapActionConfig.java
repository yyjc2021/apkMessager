package com.facebook.contacts.picker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC93744aC;
import p000X.C18P;
import p000X.C51270Op4;

/* loaded from: classes7.dex */
public final class SingleTapActionConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(50);
    public String A00;
    public String A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SingleTapActionConfig) {
                SingleTapActionConfig singleTapActionConfig = (SingleTapActionConfig) obj;
                if (!Objects.equal(this.A01, singleTapActionConfig.A01) || !Objects.equal(this.A00, singleTapActionConfig.A00) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A02), singleTapActionConfig.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this.A01.hashCode() + 31) * 31) + C18P.A05(this.A00)) * 31) + (this.A02 ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
