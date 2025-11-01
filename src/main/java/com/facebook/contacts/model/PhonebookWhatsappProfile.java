package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93744aC;

/* loaded from: classes9.dex */
public final class PhonebookWhatsappProfile implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(49);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PhonebookWhatsappProfile) {
                PhonebookWhatsappProfile phonebookWhatsappProfile = (PhonebookWhatsappProfile) obj;
                if (!Objects.equal(this.A01, phonebookWhatsappProfile.A01) || !Objects.equal(this.A00, phonebookWhatsappProfile.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
