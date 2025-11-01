package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93744aC;
import p000X.C186178pZ;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C8Y9;
import p000X.NQ3;

/* loaded from: classes5.dex */
public final class AdminMessageCta implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(25);
    public final C8Y9 A00;
    public final Integer A01;
    public final String A02;
    public final String A03;

    public AdminMessageCta(C8Y9 c8y9, Integer num, String str, String str2) {
        this.A00 = c8y9;
        this.A01 = num;
        this.A02 = str;
        this.A03 = str2;
    }

    public AdminMessageCta(Parcel parcel) {
        getClass().getClassLoader();
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (C8Y9) NQ3.A01(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = AbstractC93744aC.A0W(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = parcel.readString();
        }
        this.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdminMessageCta) {
                AdminMessageCta adminMessageCta = (AdminMessageCta) obj;
                if (!C24750yX.areEqual(this.A00, adminMessageCta.A00) || !C24750yX.areEqual(this.A01, adminMessageCta.A01) || !C24750yX.areEqual(this.A02, adminMessageCta.A02) || !C24750yX.areEqual(this.A03, adminMessageCta.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, 1))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C8Y9 c8y9 = this.A00;
        if (c8y9 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, c8y9);
        }
        C18P.A0y(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
