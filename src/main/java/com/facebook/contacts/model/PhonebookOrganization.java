package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import java.util.Arrays;
import p000X.AbstractC44810L6p;

/* loaded from: classes9.dex */
public final class PhonebookOrganization extends PhonebookContactField {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(45);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // com.facebook.contacts.model.PhonebookContactField
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PhonebookOrganization)) {
            return false;
        }
        PhonebookOrganization phonebookOrganization = (PhonebookOrganization) obj;
        return Objects.equal(this.A00, phonebookOrganization.A00) && Objects.equal(this.A06, phonebookOrganization.A06) && Objects.equal(this.A01, phonebookOrganization.A01) && Objects.equal(this.A02, phonebookOrganization.A02) && Objects.equal(this.A05, phonebookOrganization.A05) && Objects.equal(this.A04, phonebookOrganization.A04) && Objects.equal(this.A03, phonebookOrganization.A03);
    }

    @Override // com.facebook.contacts.model.PhonebookContactField
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, Integer.valueOf(super.A00), super.A01, this.A06, this.A01, this.A02, this.A05, this.A04, this.A03});
    }

    @Override // com.facebook.contacts.model.PhonebookContactField, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
        parcel.writeString(this.A06);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
    }
}
