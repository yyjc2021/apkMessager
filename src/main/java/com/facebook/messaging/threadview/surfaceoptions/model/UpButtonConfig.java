package com.facebook.messaging.threadview.surfaceoptions.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class UpButtonConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(61);
    public final CustomUpButtonConfig A00;
    public final MigUpButtonConfig A01;
    public final String A02;

    public UpButtonConfig(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (CustomUpButtonConfig) parcel.readParcelable(classLoaderA0Q);
        }
        this.A01 = parcel.readInt() != 0 ? (MigUpButtonConfig) parcel.readParcelable(classLoaderA0Q) : null;
        this.A02 = C18P.A0j(parcel);
    }

    public UpButtonConfig(CustomUpButtonConfig customUpButtonConfig, MigUpButtonConfig migUpButtonConfig, String str) {
        this.A00 = customUpButtonConfig;
        this.A01 = migUpButtonConfig;
        this.A02 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UpButtonConfig) {
                UpButtonConfig upButtonConfig = (UpButtonConfig) obj;
                if (!C24750yX.areEqual(this.A00, upButtonConfig.A00) || !C24750yX.areEqual(this.A01, upButtonConfig.A01) || !C24750yX.areEqual(this.A02, upButtonConfig.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        CustomUpButtonConfig customUpButtonConfig = this.A00;
        if (customUpButtonConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(customUpButtonConfig, i);
        }
        MigUpButtonConfig migUpButtonConfig = this.A01;
        if (migUpButtonConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(migUpButtonConfig, i);
        }
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
