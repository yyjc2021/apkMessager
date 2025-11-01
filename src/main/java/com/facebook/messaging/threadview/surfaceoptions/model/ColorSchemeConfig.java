package com.facebook.messaging.threadview.surfaceoptions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class ColorSchemeConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(85);
    public ThreadViewColorScheme A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ColorSchemeConfig) && C24750yX.areEqual(this.A00, ((ColorSchemeConfig) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.A00.writeToParcel(parcel, i);
    }
}
