package com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class PinSetupViewData$FragmentResult extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(90);
    public int A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PinSetupViewData$FragmentResult) {
                PinSetupViewData$FragmentResult pinSetupViewData$FragmentResult = (PinSetupViewData$FragmentResult) obj;
                if (this.A00 != pinSetupViewData$FragmentResult.A00 || this.A01 != pinSetupViewData$FragmentResult.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(this.A00 * 31, this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
