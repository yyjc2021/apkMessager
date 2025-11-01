package com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC32443FKk;
import p000X.EnumC34131dQ;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ListItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(93);
    public EnumC34131dQ A00;
    public EnumC32443FKk A01;
    public String A02;
    public String A03;

    public ListItem(EnumC34131dQ enumC34131dQ, EnumC32443FKk enumC32443FKk, String str, String str2) {
        C2N6.A07(str, "description");
        this.A02 = str;
        this.A01 = enumC32443FKk;
        this.A00 = enumC34131dQ;
        ECF.A1Y(str2);
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ListItem) {
                ListItem listItem = (ListItem) obj;
                if (!C24750yX.areEqual(this.A02, listItem.A02) || this.A01 != listItem.A01 || this.A00 != listItem.A00 || !C24750yX.areEqual(this.A03, listItem.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, (((C2N6.A03(this.A02) * 31) + AbstractC165647oU.A08(this.A01)) * 31) + ECJ.A01(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        AbstractC93734aB.A1J(parcel, this.A01);
        AbstractC93734aB.A1J(parcel, this.A00);
        parcel.writeString(this.A03);
    }
}
