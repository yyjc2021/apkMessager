package com.facebook.messaging.cowatch.intent.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CowatchShareSheetOptions extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(75);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchShareSheetOptions) {
                CowatchShareSheetOptions cowatchShareSheetOptions = (CowatchShareSheetOptions) obj;
                if (!C24750yX.areEqual(this.A02, cowatchShareSheetOptions.A02) || !C24750yX.areEqual(this.A00, cowatchShareSheetOptions.A00) || !C24750yX.areEqual(this.A01, cowatchShareSheetOptions.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, (AbstractC93734aB.A03(this.A02) + C18P.A05(this.A00)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
