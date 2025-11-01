package com.facebook.payments.checkout.configuration.model.bubble;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44815L6u;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;
import p000X.Lf3;

/* loaded from: classes9.dex */
public final class BubbleComponent implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(80);
    public Lf3 A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BubbleComponent) {
                BubbleComponent bubbleComponent = (BubbleComponent) obj;
                if (!C24750yX.areEqual(this.A00, bubbleComponent.A00) || !C24750yX.areEqual(this.A01, bubbleComponent.A01) || !C24750yX.areEqual(this.A02, bubbleComponent.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
