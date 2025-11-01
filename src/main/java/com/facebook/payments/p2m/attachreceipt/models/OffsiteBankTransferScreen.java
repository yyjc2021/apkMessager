package com.facebook.payments.p2m.attachreceipt.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class OffsiteBankTransferScreen implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(25);
    public BankDetailsComponent A00;
    public ConfirmButtonComponent A01;
    public PhotoUploadComponent A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof OffsiteBankTransferScreen) {
                OffsiteBankTransferScreen offsiteBankTransferScreen = (OffsiteBankTransferScreen) obj;
                if (!C24750yX.areEqual(this.A00, offsiteBankTransferScreen.A00) || !C24750yX.areEqual(this.A01, offsiteBankTransferScreen.A01) || !C24750yX.areEqual(this.A02, offsiteBankTransferScreen.A02)) {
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
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A02, i);
    }
}
