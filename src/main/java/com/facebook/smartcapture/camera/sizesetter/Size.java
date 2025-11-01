package com.facebook.smartcapture.camera.sizesetter;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes10.dex */
public final class Size implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(74);
    public int A00;
    public int A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Size) {
                Size size = (Size) obj;
                if (this.A01 != size.A01 || this.A00 != size.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0g("Size(width=", ", height=", ')', this.A01, this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
