package com.facebook.payments.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.L8J;
import p000X.Lf3;

/* loaded from: classes9.dex */
public final class ConfirmationMessageParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(89);
    public Lf3 A00;
    public ImmutableList A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ConfirmationMessageParams) {
                ConfirmationMessageParams confirmationMessageParams = (ConfirmationMessageParams) obj;
                if (!C24750yX.areEqual(this.A01, confirmationMessageParams.A01) || this.A02 != confirmationMessageParams.A02 || !C24750yX.areEqual(this.A03, confirmationMessageParams.A03) || !C24750yX.areEqual(this.A04, confirmationMessageParams.A04) || !C24750yX.areEqual(this.A00, confirmationMessageParams.A00) || !C24750yX.areEqual(this.A05, confirmationMessageParams.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A04(this.A03, (C2N6.A03(this.A01) * 31) + AbstractC165647oU.A09(this.A02)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeInt(C18P.A08(c4ggA16));
            }
        }
        AbstractC44814L6t.A16(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        AbstractC44815L6u.A0x(parcel, this.A00);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
