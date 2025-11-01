package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class IABAdsMetaCheckoutPaymentsSDKDataExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(10);
    public CheckoutSetupPayload A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABAdsMetaCheckoutPaymentsSDKDataExtension) {
                IABAdsMetaCheckoutPaymentsSDKDataExtension iABAdsMetaCheckoutPaymentsSDKDataExtension = (IABAdsMetaCheckoutPaymentsSDKDataExtension) obj;
                if (!C24750yX.areEqual(this.A00, iABAdsMetaCheckoutPaymentsSDKDataExtension.A00) || !C24750yX.areEqual(this.A01, iABAdsMetaCheckoutPaymentsSDKDataExtension.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
        parcel.writeString(this.A01);
    }
}
