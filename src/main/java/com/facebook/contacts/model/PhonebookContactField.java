package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93744aC;

/* loaded from: classes9.dex */
public class PhonebookContactField implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(39);
    public final int A00;
    public final String A01;

    public PhonebookContactField(Parcel parcel) {
        this.A00 = parcel.readInt();
        this.A01 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PhonebookContactField) {
                PhonebookContactField phonebookContactField = (PhonebookContactField) obj;
                if (this.A00 != phonebookContactField.A00 || !Objects.equal(this.A01, phonebookContactField.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(Integer.valueOf(this.A00), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
    }

    public PhonebookContactField(int i, String str) {
        this.A00 = i;
        this.A01 = str;
    }
}
