package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes9.dex */
public final class IABPostClickPersonalizationDataExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(16);
    public List A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof IABPostClickPersonalizationDataExtension) && C24750yX.areEqual(this.A00, ((IABPostClickPersonalizationDataExtension) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A00);
        while (itA12.hasNext()) {
            IabAdCreativeOptimizationConfigByType iabAdCreativeOptimizationConfigByType = (IabAdCreativeOptimizationConfigByType) itA12.next();
            if (iabAdCreativeOptimizationConfigByType == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                iabAdCreativeOptimizationConfigByType.writeToParcel(parcel, i);
            }
        }
    }
}
