package com.facebook.messaging.composer;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes6.dex */
public final class ComposerKeyboardZeroRatingParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(63);
    public ParcelableSecondaryData A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerKeyboardZeroRatingParam) {
                ComposerKeyboardZeroRatingParam composerKeyboardZeroRatingParam = (ComposerKeyboardZeroRatingParam) obj;
                if (!C24750yX.areEqual(this.A01, composerKeyboardZeroRatingParam.A01) || !C24750yX.areEqual(this.A00, composerKeyboardZeroRatingParam.A00) || !C24750yX.areEqual(this.A02, composerKeyboardZeroRatingParam.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        ParcelableSecondaryData parcelableSecondaryData = this.A00;
        if (parcelableSecondaryData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelableSecondaryData.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A02);
    }
}
