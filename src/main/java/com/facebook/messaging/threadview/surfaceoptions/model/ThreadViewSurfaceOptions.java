package com.facebook.messaging.threadview.surfaceoptions.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class ThreadViewSurfaceOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(60);
    public final ColorSchemeConfig A00;
    public final DismissConfig A01;
    public final UpButtonConfig A02;

    public ThreadViewSurfaceOptions(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (ColorSchemeConfig) parcel.readParcelable(classLoaderA0Q);
        }
        this.A01 = parcel.readInt() != 0 ? (DismissConfig) parcel.readParcelable(classLoaderA0Q) : null;
        this.A02 = (UpButtonConfig) parcel.readParcelable(classLoaderA0Q);
    }

    public ThreadViewSurfaceOptions(ColorSchemeConfig colorSchemeConfig, DismissConfig dismissConfig, UpButtonConfig upButtonConfig) {
        this.A00 = colorSchemeConfig;
        this.A01 = dismissConfig;
        this.A02 = upButtonConfig;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadViewSurfaceOptions) {
                ThreadViewSurfaceOptions threadViewSurfaceOptions = (ThreadViewSurfaceOptions) obj;
                if (!C24750yX.areEqual(this.A00, threadViewSurfaceOptions.A00) || !C24750yX.areEqual(this.A01, threadViewSurfaceOptions.A01) || !C24750yX.areEqual(this.A02, threadViewSurfaceOptions.A02)) {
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
        ColorSchemeConfig colorSchemeConfig = this.A00;
        if (colorSchemeConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(colorSchemeConfig, i);
        }
        DismissConfig dismissConfig = this.A01;
        if (dismissConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(dismissConfig, i);
        }
        parcel.writeParcelable(this.A02, i);
    }
}
