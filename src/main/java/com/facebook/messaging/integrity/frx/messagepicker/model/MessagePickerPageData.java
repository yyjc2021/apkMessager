package com.facebook.messaging.integrity.frx.messagepicker.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes5.dex */
public final class MessagePickerPageData extends C0JW implements Parcelable {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public static final Parcelable.Creator CREATOR = new ELt(55);
    public static final MessagePickerPageData A04 = new MessagePickerPageData("", null, "", null);

    public MessagePickerPageData(String str, String str2, String str3, String str4) {
        C18P.A1J(str, str3);
        this.A02 = str;
        this.A03 = str2;
        this.A01 = str3;
        this.A00 = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessagePickerPageData) {
                MessagePickerPageData messagePickerPageData = (MessagePickerPageData) obj;
                if (!C24750yX.areEqual(this.A02, messagePickerPageData.A02) || !C24750yX.areEqual(this.A03, messagePickerPageData.A03) || !C24750yX.areEqual(this.A01, messagePickerPageData.A01) || !C24750yX.areEqual(this.A00, messagePickerPageData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, (AbstractC93734aB.A03(this.A02) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A17("MessagePickerPageData(headerTitle=", this.A02, ", titleActionText=", this.A03, AbstractC36434HSp.A00(61), this.A01, ", adminText=", this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
