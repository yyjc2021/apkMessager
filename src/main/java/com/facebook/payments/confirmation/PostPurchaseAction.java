package com.facebook.payments.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AbstractC44814L6t;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class PostPurchaseAction implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(93);
    public PostPurchaseActionSpec$PostPurchaseActionData A00;
    public Integer A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PostPurchaseAction) {
                PostPurchaseAction postPurchaseAction = (PostPurchaseAction) obj;
                if (!C24750yX.areEqual(this.A02, postPurchaseAction.A02) || !C24750yX.areEqual(this.A00, postPurchaseAction.A00) || this.A01 != postPurchaseAction.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A00, C2N6.A03(this.A02));
        return (iA04 * 31) + AbstractC165647oU.A09(this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A0w(parcel, this.A00, i);
        AbstractC44814L6t.A16(parcel, this.A01);
    }
}
