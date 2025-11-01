package com.facebook.browser.lite.extensions.autofill.base.model.data.contact;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EnumC99904lX;
import p000X.L85;

/* loaded from: classes4.dex */
public final class ContactEntryModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L85(59);
    public final ContactValuesModel A00;
    public final ContactValuesSourceModel A01;
    public final EnumC99904lX A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public ContactEntryModel(ContactValuesModel contactValuesModel, ContactValuesSourceModel contactValuesSourceModel, EnumC99904lX enumC99904lX, String str, String str2, String str3, String str4, String str5, String str6) {
        C24750yX.A0G(contactValuesModel, 1);
        C24750yX.A0G(enumC99904lX, 6);
        this.A00 = contactValuesModel;
        this.A04 = str;
        this.A08 = str2;
        this.A05 = str3;
        this.A01 = contactValuesSourceModel;
        this.A02 = enumC99904lX;
        this.A06 = str4;
        this.A07 = str5;
        this.A03 = str6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ContactEntryModel) {
                ContactEntryModel contactEntryModel = (ContactEntryModel) obj;
                if (!C24750yX.areEqual(this.A00, contactEntryModel.A00) || !C24750yX.areEqual(this.A04, contactEntryModel.A04) || !C24750yX.areEqual(this.A08, contactEntryModel.A08) || !C24750yX.areEqual(this.A05, contactEntryModel.A05) || !C24750yX.areEqual(this.A01, contactEntryModel.A01) || this.A02 != contactEntryModel.A02 || !C24750yX.areEqual(this.A06, contactEntryModel.A06) || !C24750yX.areEqual(this.A07, contactEntryModel.A07) || !C24750yX.areEqual(this.A03, contactEntryModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A02, (((((((C18N.A06(this.A00) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
        parcel.writeString(this.A05);
        ContactValuesSourceModel contactValuesSourceModel = this.A01;
        if (contactValuesSourceModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            contactValuesSourceModel.writeToParcel(parcel, i);
        }
        C18N.A1D(parcel, this.A02);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A03);
    }
}
