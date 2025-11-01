package com.facebook.browser.iabcontext;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.L85;

/* loaded from: classes9.dex */
public final class IABUIConfig extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(57);
    public IABIconConfig A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof IABUIConfig) && C24750yX.areEqual(this.A00, ((IABUIConfig) obj).A00));
    }

    public int hashCode() {
        IABIconConfig iABIconConfig = this.A00;
        if (iABIconConfig == null) {
            return 0;
        }
        return iABIconConfig.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IABUIConfig(leftSecondaryIconConfig=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        IABIconConfig iABIconConfig = this.A00;
        if (iABIconConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABIconConfig.writeToParcel(parcel, i);
        }
    }
}
