package com.facebook.messaging.search.litho.listfragment;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SearchListItemFragmentConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(77);
    public String A00;

    public SearchListItemFragmentConfig(String str) {
        C2N6.A07(str, "identifierString");
        this.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof SearchListItemFragmentConfig) && C24750yX.areEqual(this.A00, ((SearchListItemFragmentConfig) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
