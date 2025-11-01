package com.facebook.messaging.business.commerce.model.retail;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.HVy;
import p000X.JDR;

/* loaded from: classes4.dex */
public final class CommerceData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(66);
    public CommerceBubbleModel A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Integer numBLW;
        C24750yX.A0G(parcel, 0);
        CommerceBubbleModel commerceBubbleModel = this.A00;
        if (commerceBubbleModel == null || (numBLW = commerceBubbleModel.BLW()) == null) {
            numBLW = C0RG.A00;
        }
        parcel.writeInt(JDR.A00(numBLW));
        parcel.writeParcelable(commerceBubbleModel, 0);
    }
}
