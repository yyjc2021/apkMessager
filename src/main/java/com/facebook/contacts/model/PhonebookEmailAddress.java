package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;

/* loaded from: classes9.dex */
public final class PhonebookEmailAddress extends PhonebookContactField {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(41);
    public String A00;
    public String A01;

    @Override // com.facebook.contacts.model.PhonebookContactField
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PhonebookEmailAddress)) {
            return false;
        }
        PhonebookEmailAddress phonebookEmailAddress = (PhonebookEmailAddress) obj;
        return Objects.equal(this.A00, phonebookEmailAddress.A00) && Objects.equal(this.A01, phonebookEmailAddress.A01);
    }

    @Override // com.facebook.contacts.model.PhonebookContactField
    public int hashCode() {
        return AbstractC44814L6t.A03(this.A00, Integer.valueOf(super.A00), super.A01, this.A01);
    }

    @Override // com.facebook.contacts.model.PhonebookContactField, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
