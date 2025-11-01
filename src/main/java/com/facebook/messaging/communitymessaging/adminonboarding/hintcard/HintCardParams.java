package com.facebook.messaging.communitymessaging.adminonboarding.hintcard;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22351AkC;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class HintCardParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C22441Alg(5);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HintCardParams) {
                HintCardParams hintCardParams = (HintCardParams) obj;
                if (!C24750yX.areEqual(this.A01, hintCardParams.A01) || !C24750yX.areEqual(this.A00, hintCardParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0y("HintCardParams(title=", this.A01, AbstractC22351AkC.A00(92), this.A00, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
