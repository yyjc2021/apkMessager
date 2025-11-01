package com.facebook.messaging.business.common.calltoaction.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C35019GjC;
import p000X.ECK;
import p000X.HRp;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CallToActionSimpleTarget implements Parcelable {
    public static final HRp CREATOR = new C35019GjC();
    public String A00;

    public CallToActionSimpleTarget(String str) {
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((CallToActionSimpleTarget) obj).A00);
    }

    public int hashCode() {
        return ECK.A04(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
