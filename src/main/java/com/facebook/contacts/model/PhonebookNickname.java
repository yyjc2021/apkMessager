package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44810L6p;

/* loaded from: classes9.dex */
public final class PhonebookNickname extends PhonebookContactField {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(44);
    public String A00;

    @Override // com.facebook.contacts.model.PhonebookContactField
    public boolean equals(Object obj) {
        return super.equals(obj) && (obj instanceof PhonebookNickname) && Objects.equal(this.A00, ((PhonebookNickname) obj).A00);
    }

    @Override // com.facebook.contacts.model.PhonebookContactField
    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A00, Integer.valueOf(super.A00), this.A01);
    }

    @Override // com.facebook.contacts.model.PhonebookContactField, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
    }
}
