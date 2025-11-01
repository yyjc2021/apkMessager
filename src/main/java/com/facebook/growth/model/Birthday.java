package com.facebook.growth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44810L6p;

/* loaded from: classes9.dex */
public final class Birthday implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(97);
    public int A00;
    public int A01;
    public int A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof Birthday)) {
                Birthday birthday = (Birthday) obj;
                if (!Objects.equal(Integer.valueOf(this.A00), Integer.valueOf(birthday.A00)) || !Objects.equal(Integer.valueOf(this.A01), Integer.valueOf(birthday.A01)) || !Objects.equal(Integer.valueOf(this.A02), Integer.valueOf(birthday.A02))) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
    }
}
