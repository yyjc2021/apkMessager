package com.facebook.payments.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC44815L6u;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C58462jc;
import p000X.ECK;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class ConfirmationViewParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(90);
    public C58462jc A00;
    public ConfirmationMessageParams A01;
    public ConfirmationMessageParams A02;
    public HeroImageParams A03;
    public PostPurchaseAction A04;
    public ImmutableList A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ConfirmationViewParams) {
                ConfirmationViewParams confirmationViewParams = (ConfirmationViewParams) obj;
                if (!C24750yX.areEqual(this.A00, confirmationViewParams.A00) || !C24750yX.areEqual(this.A01, confirmationViewParams.A01) || !C24750yX.areEqual(this.A02, confirmationViewParams.A02) || !C24750yX.areEqual(this.A03, confirmationViewParams.A03) || !C24750yX.areEqual(this.A04, confirmationViewParams.A04) || !C24750yX.areEqual(this.A05, confirmationViewParams.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0x(parcel, this.A00);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A02, i);
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A04, i);
        ImmutableList immutableList = this.A05;
        if (immutableList == null) {
            parcel.writeInt(0);
            return;
        }
        C4GG c4ggA16 = ECK.A16(parcel, immutableList);
        while (c4ggA16.hasNext()) {
            parcel.writeParcelable((PostPurchaseAction) c4ggA16.next(), i);
        }
    }
}
