package com.facebook.messaging.search.constants;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC1721982k;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C4BU;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class FreeFormDataSourceIdentifier implements DataSourceIdentifier {
    public static final Parcelable.Creator CREATOR = EGL.A00(71);
    public String A00;

    @Override // p000X.C4BU
    public String AxF() {
        return this.A00;
    }

    @Override // p000X.HNT
    public String BJC() {
        return AbstractC1721982k.A00(C0RG.A00);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof DataSourceIdentifier) {
            return C24750yX.areEqual(this.A00, ((C4BU) obj).AxF());
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
