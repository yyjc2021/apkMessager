package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import java.util.Arrays;
import p000X.AbstractC44810L6p;

/* loaded from: classes9.dex */
public final class PhonebookContactMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(40);
    public int A00;
    public long A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PhonebookContactMetadata) {
                PhonebookContactMetadata phonebookContactMetadata = (PhonebookContactMetadata) obj;
                if (!Objects.equal(this.A02, phonebookContactMetadata.A02) || this.A00 != phonebookContactMetadata.A00 || this.A08 != phonebookContactMetadata.A08 || this.A01 != phonebookContactMetadata.A01 || this.A04 != phonebookContactMetadata.A04 || this.A05 != phonebookContactMetadata.A05 || this.A07 != phonebookContactMetadata.A07 || this.A06 != phonebookContactMetadata.A06 || !Objects.equal(this.A03, phonebookContactMetadata.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, Integer.valueOf(this.A00), Boolean.valueOf(this.A08), Long.valueOf(this.A01), Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), Boolean.valueOf(this.A07), Boolean.valueOf(this.A06), this.A03});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A03);
    }
}
