package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes9.dex */
public final class IABAgenticSheetEntrypointPostClickDataExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(12);
    public String A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof IABAgenticSheetEntrypointPostClickDataExtension) && C24750yX.areEqual(this.A00, ((IABAgenticSheetEntrypointPostClickDataExtension) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0a("IABAgenticSheetEntrypointPostClickDataExtension(pageProfilePicUriString=", this.A00, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
