package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes9.dex */
public final class IabAdCreativeOptimizationConfigByType extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(18);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IabAdCreativeOptimizationConfigByType) {
                IabAdCreativeOptimizationConfigByType iabAdCreativeOptimizationConfigByType = (IabAdCreativeOptimizationConfigByType) obj;
                if (!C24750yX.areEqual(this.A00, iabAdCreativeOptimizationConfigByType.A00) || !C24750yX.areEqual(this.A01, iabAdCreativeOptimizationConfigByType.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
