package com.facebook.payments.checkout.configuration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.checkout.configuration.model.bubble.BubbleComponent;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CheckoutInformation implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(68);
    public CheckoutEntityScreenComponent A00;
    public BubbleComponent A01;
    public ImmutableList A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CheckoutInformation) {
                CheckoutInformation checkoutInformation = (CheckoutInformation) obj;
                if (!C24750yX.areEqual(this.A01, checkoutInformation.A01) || !C24750yX.areEqual(this.A00, checkoutInformation.A00) || !C24750yX.areEqual(this.A02, checkoutInformation.A02) || !C24750yX.areEqual(this.A03, checkoutInformation.A03) || !C24750yX.areEqual(this.A04, checkoutInformation.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        BubbleComponent bubbleComponent = this.A01;
        if (bubbleComponent == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bubbleComponent.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A00, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
    }
}
