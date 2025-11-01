package com.facebook.messaging.neue.contactpicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.quicksilver.common.sharing.GamesContextPickerFilterParams;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import p000X.AbstractC29281Ij;
import p000X.C51T;
import p000X.EIV;
import p000X.FL0;

/* loaded from: classes7.dex */
public final class ContactPickerParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(55);
    public long A00;
    public Bundle A01;
    public SingleTapActionConfig A02;
    public FL0 A03;
    public GamesContextPickerFilterParams A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ContactPickerParams)) {
            return false;
        }
        ContactPickerParams contactPickerParams = (ContactPickerParams) obj;
        return this.A0E == contactPickerParams.A0E && this.A0F == contactPickerParams.A0F && this.A0G == contactPickerParams.A0G && this.A0H == contactPickerParams.A0H && this.A0A == contactPickerParams.A0A && this.A0I == contactPickerParams.A0I && this.A0J == contactPickerParams.A0J && this.A0K == contactPickerParams.A0K && Objects.equal(this.A03, contactPickerParams.A03) && AbstractC29281Ij.A0B(this.A09, contactPickerParams.A09) && Objects.equal(this.A06, contactPickerParams.A06) && Objects.equal(this.A07, contactPickerParams.A07) && Objects.equal(this.A08, contactPickerParams.A08) && Objects.equal(this.A05, contactPickerParams.A05) && Objects.equal(this.A01, contactPickerParams.A01) && Objects.equal(this.A02, contactPickerParams.A02) && Objects.equal(this.A04, contactPickerParams.A04) && this.A00 == contactPickerParams.A00 && this.A0B == contactPickerParams.A0B && this.A0D == contactPickerParams.A0D && this.A0C == contactPickerParams.A0C;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A0E), Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0I), Boolean.valueOf(this.A0J), Boolean.valueOf(this.A0K), this.A03, this.A09, this.A06, this.A07, this.A08, this.A05, this.A01, this.A04, Long.valueOf(this.A00), Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0C)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        C51T.A0F(parcel, this.A03);
        parcel.writeString(this.A09);
        parcel.writeList(this.A06);
        parcel.writeList(this.A07);
        ImmutableList immutableList = this.A08;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeStringList(immutableList);
        }
        parcel.writeList(this.A05);
        parcel.writeBundle(this.A01);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
    }
}
