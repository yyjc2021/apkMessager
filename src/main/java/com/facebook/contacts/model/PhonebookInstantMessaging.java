package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import java.util.Arrays;
import p000X.AbstractC44810L6p;

/* loaded from: classes9.dex */
public final class PhonebookInstantMessaging extends PhonebookContactField {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(43);
    public String A00;
    public String A01;
    public String A02;

    @Override // com.facebook.contacts.model.PhonebookContactField
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PhonebookInstantMessaging)) {
            return false;
        }
        PhonebookInstantMessaging phonebookInstantMessaging = (PhonebookInstantMessaging) obj;
        return Objects.equal(this.A01, phonebookInstantMessaging.A01) && Objects.equal(this.A02, phonebookInstantMessaging.A02) && Objects.equal(this.A00, phonebookInstantMessaging.A00);
    }

    @Override // com.facebook.contacts.model.PhonebookContactField
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, Integer.valueOf(super.A00), super.A01, this.A02, this.A00});
    }

    @Override // com.facebook.contacts.model.PhonebookContactField, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
    }
}
