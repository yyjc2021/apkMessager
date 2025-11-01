package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import java.util.Arrays;
import p000X.AbstractC44810L6p;

/* loaded from: classes9.dex */
public final class PhonebookAddress extends PhonebookContactField {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(37);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    @Override // com.facebook.contacts.model.PhonebookContactField
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PhonebookAddress)) {
            return false;
        }
        PhonebookAddress phonebookAddress = (PhonebookAddress) obj;
        return Objects.equal(this.A02, phonebookAddress.A02) && Objects.equal(this.A07, phonebookAddress.A07) && Objects.equal(this.A04, phonebookAddress.A04) && Objects.equal(this.A03, phonebookAddress.A03) && Objects.equal(this.A00, phonebookAddress.A00) && Objects.equal(this.A06, phonebookAddress.A06) && Objects.equal(this.A05, phonebookAddress.A05) && Objects.equal(this.A01, phonebookAddress.A01);
    }

    @Override // com.facebook.contacts.model.PhonebookContactField
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, Integer.valueOf(super.A00), super.A01, this.A07, this.A04, this.A03, this.A00, this.A06, this.A05, this.A01});
    }

    @Override // com.facebook.contacts.model.PhonebookContactField, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A07);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A01);
    }
}
