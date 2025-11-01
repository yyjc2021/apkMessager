package com.facebook.activation.otms.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.C48760NRu;
import p000X.EnumC56751SUl;

/* loaded from: classes9.dex */
public final class OTMSContextualEntrypoint implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(84);
    public EnumC56751SUl A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof OTMSContextualEntrypoint) && this.A00 == ((OTMSContextualEntrypoint) obj).A00);
    }

    public int hashCode() {
        return AbstractC165647oU.A08(this.A00) + 31;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this.A00);
    }
}
